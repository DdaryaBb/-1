import java.util.Random;

public class Main{

    interface SecretProm {
        void makePromise(Person p1, Person p2);
    }

    public static void main(String[] args) {
        Random random = new Random();

        double crispinHonesty = 0.6 + random.nextDouble() * 0.4; 
        double aprilTrust = 0.3 + random.nextDouble() * 0.6;     
        double trottiFox = 0.4 + random.nextDouble() * 0.5; 
        int boxPlace = 3 + random.nextInt(2);                  

        Crispin crispin = new Crispin("Криспин", CrispinForm.BIRD, crispinHonesty);
        April april = new April("Эйприл", aprilTrust, boxPlace);
        Trotti trotti = new Trotti("Тротти", trottiFox);
        Window towerWindow = new Window("Окно башни Эйприл");

        Jewelry[] treasures = {
            new Jewelry("Пара бриллиантовых сережек", "Бриллиант", 9),
            new Jewelry("Браслет с громадным изумрудом", "Изумруд", 10),
            new Jewelry("Часы из огромной жемчужины", "Жемчуг", 8),
            new Jewelry("Диадема с рубинами", "Рубин", 10),
            new Jewelry("Ожерелье из лунного камня", "Лунный камень", 7)
        };

        System.out.println(crispin);
        System.out.println(april);
        System.out.println(trotti + "\n");

        Time nowTime = Time.DAY;
        System.out.println("Время суток: " + nowTime.getTitle());
        trotti.sayUltimatum(crispin);
        trotti.spreadGossip(april, "Криспин женился на мне и забыл тебя!");

        System.out.println("\nПопытка нарушить расписание:");
        try {
            towerWindow.secretMeeting(crispin, april, nowTime);
        } catch (Security e) {
            System.out.println(e.getMessage());
            System.out.println(" Криспин решает дождаться темноты.\n");
        }

        nowTime = Time.NIGHT;
        System.out.println("Время суток: " + nowTime.getTitle());
        try {
            crispin.flyTo("Окно башни Эйприл");
            towerWindow.secretMeeting(crispin, april, nowTime);
            crispin.tellTruth(april, "Тротти лжет! Меня заманили во дворец и дали выбор: стать птицей или жениться на твоей сестре.");

            SecretProm nightPromise = new SecretProm() {
                @Override
                public void makePromise(Person p1, Person p2) {
                    System.out.println(p1.getName() + " и " + p2.getName() + " проговорили всю ночь и пообещали друг другу встречаться каждую ночь у окна!");
                }
            };
            nightPromise.makePromise(crispin, april);

            crispin.flyTo("Королевский замок");
            crispin.flyTo("Окно башни Эйприл");
            crispin.giveGift(april, treasures[0]);
            april.reactToTime(nowTime);
        } catch (Security e) {
            System.out.println(e.getMessage());
        }

        nowTime = Time.DAY;
        System.out.println("\nВремя суток: " + nowTime.getTitle());
        crispin.reactToTime(nowTime);
        april.reactToTime(nowTime);
        towerWindow.close();

        for (int night = 2; night <= 4; night++) {
            nowTime = Time.NIGHT;
            System.out.println("\nВремя суток: " + nowTime.getTitle());
            try {
                crispin.flyTo("Дворец");
                Jewelry gift = (night - 1 < treasures.length)
                        ? treasures[night - 1]
                        : treasures[random.nextInt(treasures.length)];

                crispin.flyTo("Окно башни Эйприл");
                towerWindow.secretMeeting(crispin, april, nowTime);
                crispin.giveGift(april, gift);
                april.reactToTime(nowTime);
            } catch (Security e) {
                System.out.println(e.getMessage());
            }

            nowTime = Time.DAY;
            System.out.println("Наступает " + nowTime.getTitle());
            april.reactToTime(nowTime);
            towerWindow.close();
        }

        april.valueCollect();
    }
}