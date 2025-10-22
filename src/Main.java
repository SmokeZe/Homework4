public class Main {

    public static void main(String[] args) {
        System.out.println("Задача 1");
        int age = 17;
        if (age >= 18) {
            System.out.println("Он совершеннолетний");
        } else {
            System.out.println("Он не совершеннолетний, придется подождать");
        }

        System.out.println("Задача 2");
        int temperature = 3;
        if (temperature < 5) {
            System.out.println("На улице " + temperature + " градусов, нужно надеть шапку.");
        } else {
            System.out.println("На улице " + temperature + " градусов, можно идти без шапки.");
        }

        System.out.println("Задача 3");
        int speed = 70;
        if (speed > 60) {
            System.out.println("Если скорость " + speed + " км/ч, придется заплатить штраф.");
        } else if (speed == 60) {
            System.out.println("Если скорость " + speed + " км/ч, вы на границе допустимого, будьте осторожны.");
        } else {
            System.out.println("Если скорость " + speed + " км/ч, можно ездить спокойно.");
        }
        System.out.println("Задача 4");
        int years = 10;
        if (years >= 2 && years <= 6) {
            System.out.println("Если возраст человека равен " + years + ", то ему нужно ходить в детский сад");
        } else if (years >= 7 && years <= 17) {
            System.out.println("Если возраст человека равен " + years + ", то ему нужно ходить в школу");
        } else if (years >= 18 && years <= 24) {
            System.out.println("Если возраст человека равен " + years + ", то его место в университете");
        } else {
            System.out.println("Если возраст человека равен " + years + ", то ему пора ходить на работу");
        }
        System.out.println("Задача 5");
        int childAge = 4;
        if (childAge < 5) {
            System.out.println("Если возраст ребенка равен " + childAge + ", то он не может кататься на аттракционе");
        } else if (childAge >= 5 && childAge < 14) {
            System.out.println("Если возраст ребенка равен " + childAge + ", то он может кататься на аттракционе в сопровождении");
        } else {
            System.out.println("Если возраст ребенка равен " + childAge + ", то он может кататься на аттракционе без сопровождения");
        }
        System.out.println("Задача 6");
        int totalCapacity = 102;
        int seatedCapacity = 60;
        int currentPassengers = 70;

        if (currentPassengers < seatedCapacity) {
            System.out.println("В вагоне есть сидячие места.");
        } else if (currentPassengers < totalCapacity) {
            System.out.println("В вагоне есть стоячие места.");
        } else {
            System.out.println("Вагон полностью забит.");
        }

        System.out.println("Задача 7");
        int one = 15;
        int two = 21;
        int three = 18;

        if (one >= two && one >= three) {
            System.out.println("Самое большое число: " + one);
        } else if (two >= one && two >= three) {
            System.out.println("Самое большое число: " + two);
        } else {
            System.out.println("Самое большое число: " + three);
        }
    }
}

