
import java.awt.*;
import javax.swing.*;

public class Main {
    public static void main(String[] args) {

        JFrame f = new JFrame("AI Chatbot");

        JTextArea area = new JTextArea();
        JTextField input = new JTextField();
        JButton send = new JButton("Send");

        area.setEditable(false);

        f.setLayout(new BorderLayout());

        f.add(new JScrollPane(area), BorderLayout.CENTER);

        JPanel p = new JPanel(new BorderLayout());
        p.add(input, BorderLayout.CENTER);
        p.add(send, BorderLayout.EAST);

        f.add(p, BorderLayout.SOUTH);

        send.addActionListener(e -> {

            String msg = input.getText().toLowerCase();

            area.append("You: " + msg + "\n");

            String reply = "";

            if (msg.contains("hello") || msg.contains("hi")) {
                reply = "Hello! How can I help you?";
            }
            else if (msg.contains("name")) {
                reply = "I am an AI Chatbot.";
            }
            else if (msg.contains("java")) {
                reply = "Java is a programming language.";
            }
            else if (msg.contains("python")) {
                reply = "Python is an easy programming language.";
            }
            else if (msg.contains("internship")) {
                reply = "Welcome to the internship!";
            }
            else if (msg.contains("thanks")) {
                reply = "You are welcome!";
            }
            else if (msg.contains("bye")) {
                reply = "Goodbye! Have a nice day.";
            }
            else if(msg.contains("hi codealphaa")){
                reply = "vanakkam all!";
            }
            else {
                reply = "Sorry, I don't understand.";
            }

            area.append("Bot: " + reply + "\n\n");

            input.setText("");
        });

        f.setSize(450, 400);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
}
