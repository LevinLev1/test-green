const responseOutput = document.getElementById("responseOutput");

const idInstanceInput = document.getElementById("idInstance");
const apiTokenInstanceInput = document.getElementById("apiTokenInstance");
const messagePhoneInput = document.getElementById("messagePhone");
const messageTextInput = document.getElementById("messageText");
const filePhoneInput = document.getElementById("filePhone");
const fileUrlInput = document.getElementById("fileUrl");

const getSettingsButton = document.getElementById("getSettingsButton");
const getStateInstanceButton = document.getElementById("getStateInstanceButton");
const sendMessageButton = document.getElementById("sendMessageButton");
const sendFileByUrlButton = document.getElementById("sendFileByUrlButton");

function readValue(element) {
    return element.value.trim();
}

function requireFields(fields) {
    for (const field of fields) {
        if (!readValue(field.element)) {
            showResponse({
                status: 400,
                error: "Validation failed",
                details: { [field.name]: "must not be blank" }
            });
            return false;
        }
    }
    return true;
}

function showResponse(payload) {
    responseOutput.value = typeof payload === "string"
        ? payload
        : JSON.stringify(payload, null, 2);
}

async function callApi(path, body, button) {
    button.disabled = true;
    try {
        const response = await fetch(path, {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(body)
        });
        const text = await response.text();
        let payload;
        try {
            payload = text ? JSON.parse(text) : {};
        } catch (error) {
            payload = text;
        }
        showResponse(payload);
    } catch (error) {
        showResponse({
            status: 500,
            error: "Network error",
            details: error.message
        });
    } finally {
        button.disabled = false;
    }
}

function instanceBody() {
    return {
        idInstance: readValue(idInstanceInput),
        apiTokenInstance: readValue(apiTokenInstanceInput)
    };
}

getSettingsButton.addEventListener("click", () => {
    if (!requireFields([
        { element: idInstanceInput, name: "idInstance" },
        { element: apiTokenInstanceInput, name: "apiTokenInstance" }
    ])) {
        return;
    }
    callApi("/api/green/getSettings", instanceBody(), getSettingsButton);
});

getStateInstanceButton.addEventListener("click", () => {
    if (!requireFields([
        { element: idInstanceInput, name: "idInstance" },
        { element: apiTokenInstanceInput, name: "apiTokenInstance" }
    ])) {
        return;
    }
    callApi("/api/green/getStateInstance", instanceBody(), getStateInstanceButton);
});

sendMessageButton.addEventListener("click", () => {
    if (!requireFields([
        { element: idInstanceInput, name: "idInstance" },
        { element: apiTokenInstanceInput, name: "apiTokenInstance" },
        { element: messagePhoneInput, name: "phone" },
        { element: messageTextInput, name: "message" }
    ])) {
        return;
    }
    callApi("/api/green/sendMessage", {
        ...instanceBody(),
        phone: readValue(messagePhoneInput),
        message: readValue(messageTextInput)
    }, sendMessageButton);
});

sendFileByUrlButton.addEventListener("click", () => {
    if (!requireFields([
        { element: idInstanceInput, name: "idInstance" },
        { element: apiTokenInstanceInput, name: "apiTokenInstance" },
        { element: filePhoneInput, name: "phone" },
        { element: fileUrlInput, name: "urlFile" }
    ])) {
        return;
    }
    callApi("/api/green/sendFileByUrl", {
        ...instanceBody(),
        phone: readValue(filePhoneInput),
        urlFile: readValue(fileUrlInput)
    }, sendFileByUrlButton);
});
