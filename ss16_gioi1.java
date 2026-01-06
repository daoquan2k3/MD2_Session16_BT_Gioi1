package ss16;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ss16_gioi1 {
    public static List<Message> messageList = new ArrayList<Message>();
    public static DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
    public static class Message {
        private String sender;
        private String content;
        LocalDateTime timestamp;
        public Message(){}
        public Message(String sender, String content, LocalDateTime timestamp) {
            this.sender = sender;
            this.content = content;
            this.timestamp = timestamp;
        }

        public String getSender() {
            return sender;
        }

        public void setSender(String sender) {
            this.sender = sender;
        }

        public String getContent() {
            return content;
        }

        public void setContent(String content) {
            this.content = content;
        }

        public LocalDateTime getTimestamp() {
            return timestamp;
        }

        public void setTimestamp(LocalDateTime timestamp) {
            this.timestamp = timestamp;
        }

        @Override
        public String toString() {
            return "Message{" +
                    "sender='" + sender + '\'' +
                    ", content='" + content + '\'' +
                    ", timestamp=" + timestamp +
                    '}';
        }

        void sendMessage(Scanner sc){
            System.out.println("Nhập tên người gửi: ");
            String sender = sc.nextLine();
            System.out.println("Nhập nội dung: ");
            String content = sc.nextLine();

            LocalDateTime timestamp = LocalDateTime.now();
            Message message = new Message(sender, content, timestamp);
            messageList.add(message);
            System.out.println("Gửi tin nhắn thành công");
        }

        void displayData(Scanner sc) {
            for(Message message : messageList){
                System.out.println(message.toString());
            }
        }


        void filMessageBySender(Scanner sc) {
            System.out.println("Nhập tên người gửi cần tìm: ");
            String sender = sc.nextLine();
            messageList.stream()
                    .filter(message -> message.getSender().equalsIgnoreCase(sender))
                    .forEach(System.out::println);
        }

        void filMessageByDate(Scanner sc) {
            System.out.println("Nhập ngày gửi cần lọc: ");
            LocalDateTime date = LocalDateTime.parse(sc.nextLine(), dtf);
            messageList.stream()
                    .filter(message -> message.getTimestamp().isAfter(date))
                    .forEach(System.out::println);
        }
    }

    static void main() {
        Scanner sc = new Scanner(System.in);
        Message message = new Message();
        message.sendMessage(sc);
        System.out.println("Nhập 'history' để xem lịch sử, hoặc 'filter' để lọc tin nhắn theo người gửi, hoặc 'date' để lọc theo ngày: ");
        String input = sc.nextLine();
        if(input.equals("history")){
            message.displayData(sc);
        } else if(input.equals("filter")){
            message.filMessageBySender(sc);
        } else if(input.equals("date")){
            message.filMessageByDate(sc);
        }else {
            System.out.println("Đầu vào sai!");
        }
        sc.close();
    }
}
