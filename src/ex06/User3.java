package ex06;

import Ex05.InvalidAgeException;

public class User3 {
    private String name;
    private int age;

    public String getName() {
        return name;
    }

    public void setName(String name) {

        // Defensive Programming
        if (name == null || name.trim().isEmpty()) {
            System.out.println("Tên không hợp lệ!");
            return;
        }

        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) throws InvalidAgeException {

        if (age < 0) {
            throw new InvalidAgeException("Tuổi không thể âm!");
        }

        this.age = age;
    }
}
