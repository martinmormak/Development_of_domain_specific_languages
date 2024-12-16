const appDiv = document.getElementById('app');
const chatWindow = document.createElement("div");


export function startDialog() {
    appDiv.innerHTML = '';

    appDiv.appendChild(chatWindow);
    chatWindow.className = 'chatWindow';

    addUserChatBubble("user", "hello");
    addUserChatBubble("chatbot", "Lorem Ipsum is simply dummy text of the printing and typesetting industry. Lorem Ipsum has been the industry's standard dummy text ever since the 1500s, when an unknown printer took a galley of type and scrambled it to make a type specimen book. It has survived not only five centuries, but also the leap into electronic typesetting, remaining essentially unchanged. It was popularised in the 1960s with the release of Letraset sheets containing Lorem Ipsum passages, and more recently with desktop publishing software like Aldus PageMaker including versions of Lorem Ipsum.");
    addUserChatBubble("user", "ok");



}

function addUserChatBubble(sender, message) {

    const messageContainer = document.createElement("div");

    if (sender === "chatbot") {
        messageContainer.className = "message-container chatbot-container";
    } else {
        messageContainer.className = "message-container user-container";
    }

    const userIcon = document.createElement("img");
    userIcon.className = "user-icon";
    userIcon.src = sender === "chatbot" ? "../images/bot_img.png" : "../images/user_img.png";


    const bubble = document.createElement("div");
    bubble.className = `bubble ${sender}`;
    bubble.textContent = message;

    if (sender === "chatbot") {
        messageContainer.appendChild(userIcon);
        messageContainer.appendChild(bubble);
    } else {
        messageContainer.appendChild(bubble);
        messageContainer.appendChild(userIcon);
    }



    chatWindow.appendChild(messageContainer);




}