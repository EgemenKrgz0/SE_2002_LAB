package dip.good_practice;

public class NotificationApp{
        private MessageService service;

        public NotificationApp(MessageService service) {
            this.service = service;
        }

        public void NotificationApp(String message) {
            service.send(message);
        }
    }