void main() {
    List<ZooAnimal> animals = new ArrayList<>();

    animals.add(new Elephant("Dambo"));
    animals.add(new Monkey("King-Kong"));

    for (ZooAnimal animal : animals) {
        animal.makeSound();
    }

    //---------------------------------------------------//

    List<Notification> notifications = new ArrayList<>();

    notifications.add(new EmailNotification("Masha", "masha@mail.ru"));
    notifications.add(new PushNotification("Masha", 12345));

    for (Notification notification : notifications) {
        notification.send();
        notification.printInfo();
    }
}
