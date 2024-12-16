const appDiv = document.getElementById('app');
const chatWindow = document.createElement("div");
const inputDiv = document.createElement("div");
const inputField = document.createElement("input");
const sendButton = document.createElement("button");

export function startDialog() {
    appDiv.innerHTML = '';
    inputDiv.appendChild(inputField);
    inputDiv.appendChild(sendButton);

    sendButton.className = "sendButton";


    appDiv.appendChild(chatWindow);
    appDiv.appendChild(inputDiv);


    addUserChatBubble("user", "hello");
    addUserChatBubble("chatbot", "Lorem Ipsum is simply dummy text of the printing and typesetting industry. Lorem Ipsum has been the industry's standard dummy text ever since the 1500s, when an unknown printer took a galley of type and scrambled it to make a type specimen book. It has survived not only five centuries, but also the leap into electronic typesetting, remaining essentially unchanged. It was popularised in the 1960s with the release of Letraset sheets containing Lorem Ipsum passages, and more recently with desktop publishing software like Aldus PageMaker including versions of Lorem Ipsum.");




}

function addUserChatBubble(sender, message) {
    const bubble = document.createElement("div");
    bubble.className = `bubble ${sender}`;
    bubble.textContent = message;
    chatWindow.appendChild(bubble);

}