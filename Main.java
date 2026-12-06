import java.util.*;
import java.util.stream.Collectors;

enum Sex {
    MAN,
    WOMAN
}

enum Education {
    ELEMENTARY,
    SECONDARY,
    FURTHER,
    HIGHER
}

class Person {

    private String name;
    private String family;
    private Integer age;
    private Sex sex;
    private Education education;

    public Person(String name, String family, int age, Sex sex, Education education) {
        this.name = name;
        this.family = family;
        this.age = age;
        this.sex = sex;
        this.education = education;
    }

    public String getName() {
        return name;
    }

    public String getFamily() {
        return family;
    }

    public Integer getAge() {
        return age;
    }

    public Sex getSex() {
        return sex;
    }

    public Education getEducation() {
        return education;
    }

    @Override
    public String toString() {
        return "Person{" +
                "name='" + name + '\'' +
                ", family='" + family + '\'' +
                ", age=" + age +
                ", sex=" + sex +
                ", education=" + education +
                '}';
    }
}

public class Main {

    public static void main(String[] args) {

        List<String> names = Arrays.asList(
                "Jack", "Connor", "Harry", "George", "Samuel", "John"
        );

        List<String> families = Arrays.asList(
                "Evans", "Young", "Harris", "Wilson",
                "Davies", "Adamson", "Brown"
        );

        Collection<Person> persons = new ArrayList<>();

        Random random = new Random();

        // Создаем 10 миллионов человек
        for (int i = 0; i < 10_000_000; i++) {

            persons.add(new Person(
                    names.get(random.nextInt(names.size())),
                    families.get(random.nextInt(families.size())),
                    random.nextInt(100),
                    Sex.values()[random.nextInt(Sex.values().length)],
                    Education.values()[random.nextInt(Education.values().length)]
            ));
        }

        // 1. Находим количество несовершеннолетних
        long minors = persons.stream()
                .filter(person -> person.getAge() < 18)
                .count();

        System.out.println("Количество несовершеннолетних: " + minors);


        // 2. Получаем список фамилий призывников
        List<String> recruits = persons.stream()
                .filter(person -> person.getSex() == Sex.MAN)
                .filter(person -> person.getAge() >= 18 && person.getAge() <= 27)
                .map(Person::getFamily)
                .collect(Collectors.toList());

        System.out.println("Количество призывников: " + recruits.size());
        System.out.println("Фамилии первых 20 призывников: " +
                recruits.stream().limit(20).collect(Collectors.toList()));


        // 3. Получаем список работоспособных людей
        // с высшим образованием, отсортированный по фамилии
        List<Person> workingPeople = persons.stream()
                .filter(person -> person.getEducation() == Education.HIGHER)
                .filter(person ->
                        (person.getSex() == Sex.WOMAN &&
                                person.getAge() >= 18 && person.getAge() <= 60)
                                ||
                                (person.getSex() == Sex.MAN &&
                                        person.getAge() >= 18 && person.getAge() <= 65)
                )
                .sorted(Comparator.comparing(Person::getFamily))
                .collect(Collectors.toList());

        System.out.println("Количество работоспособных людей: " +
                workingPeople.size());

        System.out.println("Первые 10 человек из списка:");
        workingPeople.stream()
                .limit(10)
                .forEach(System.out::println);
    }
}
