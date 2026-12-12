void main() {
    BankAccount bankAccountForUser1 = new BankAccount("Xalid" , 12);
    BankAccount bankAccountForUser2 = new BankAccount("Selcan" , 32);
    System.out.println("======  Balance Before Deposit and Witdrawal For User 1  ======");
    System.out.println(bankAccountForUser1.displayBalance());

    System.out.println("======  Balance Before Deposit and Witdrawal For User 2  ======");
    System.out.println(bankAccountForUser2.displayBalance());

    System.out.println("======  Balance After Deposit For User 1  ======");
    bankAccountForUser1.deposit(12);
    System.out.println(bankAccountForUser1.displayBalance());

    System.out.println("======  Balance After Deposit For User 2  ======");
    bankAccountForUser2.deposit(40);
    System.out.println(bankAccountForUser2.displayBalance());

    System.out.println("======  Balance After Withdraw For User 1  ======");
    bankAccountForUser1.withdraw(30);
    System.out.println(bankAccountForUser1.displayBalance());

    System.out.println("======  Balance After Witdrawal For User 2  ======");
    bankAccountForUser2.withdraw(21);
    System.out.println(bankAccountForUser2.displayBalance());

    System.out.println("=== For Student ===");

    Student student = new Student("Ali" , 20 , 85);

    System.out.println("Example output:");
    System.out.println(student.study());
    System.out.println(student.introduce());
    System.out.println(student.displayGrade());

    System.out.println("====== For Animals ======");

    System.out.println("=== For Dog ===");

    Dog dog = new Dog("Bobik");
    System.out.println(dog.makeSound());
    System.out.println(dog.eat());
    System.out.println(dog.sleep());

    System.out.println("=== For Cat ===");

    Cat cat = new Cat("CotLeapol");
    System.out.println(cat.makeSound());
    System.out.println(cat.eat());
    System.out.println(cat.sleep());

    System.out.println("=== For Bird ===");

    Bird bird = new Bird("CivCiv");
    System.out.println(bird.makeSound());
    System.out.println(bird.eat());
    System.out.println(bird.sleep());
}
