package com.example.hello;
import java.util.*;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import com.example.hello.model.*;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@SpringBootApplication(exclude = {
        org.springframework.boot.autoconfigure.r2dbc.R2dbcAutoConfiguration.class
})
public class Main {
    public static void main(String[] args) {
        SpringApplication.run(Main.class, args);
        System.out.println("Hello and welcome!");

//        tryInheritences();
//        tryCollections();
//        tryGenerics();
//        tryStreams();
//        tryFunctional();
//        tryPredicates();
//        tryConcurrency();
    }

    public static void tryInheritences() {
        List<Pet> pets = new ArrayList<Pet>();

        Cat cat = new Cat("Biscuit");
        Dog dog = null;
        Dog dog2 = new Dog("Cat2");

        try {
            dog = new Dog("Catt");
            dog.breed = Breed.SHIBA;
        }
        catch(IllegalArgumentException ex) {
            System.out.println("STRAIGHT TO JAIL.");
        }

        if (dog != null) {
            pets.add(dog);
        }

        pets.add(cat);
        pets.add(dog2);

        for (Pet pet : pets) {
            pet.play();
            pet.cuddle();
        }

        System.out.println(Animal.getCount());
        System.out.println(Animal.getNames());

        int x = 10;
        int y = 0;

        try {
            System.out.println(x / y);
        }
        catch(ArithmeticException ex) {
            System.out.println("Time to go back to school.");
        }

        System.out.println(dog.breed);
    }
    public static void tryCollections() {
        int[] nums = new int[5];
        List<Integer> numsList = new ArrayList<Integer>();
        Set<String> pets = new HashSet<>();
        Map<String, String> petSounds = new HashMap<>();

        for(int i = 0; i < nums.length; i++) {
            nums[i] = i;
            numsList.add(i);
        }

        numsList.add(2, 99);
        numsList.remove(2);
        numsList.remove((Integer) 2);

        for (int num : nums) {
            System.out.println(num);
        }

        for (int num : numsList) {
            System.out.println(num);
        }

        pets.add("Dog");
        pets.add("Cat");
        pets.add("Dog");

        for (String pet : pets) {
            System.out.println(pet);
        }

        petSounds.put("Cat", "HISS!");
        petSounds.put("Cat", "Purr...");
        petSounds.put("Dog", "Woof!");

        System.out.println(petSounds);

        for (Map.Entry<String, String> entry : petSounds.entrySet()) {
            System.out.println(entry.getKey() + " says: " + entry.getValue());
        }
    }
    public static void tryGenerics() {
        Box<String> box = new Box<>();

        box.putInBox("Severed Head");
        box.putInBox(("Mirror"));

        Box<List<Integer>> boxOfLists = new Box<>();
        List<Integer> nums = Arrays.asList(10, 20, 30);
        boxOfLists.putInBox(nums);

        Crate<String> stringCrate = new Crate<>();
        stringCrate.pack("Chopped Fingertip");
        stringCrate.pack("Severed Head");
        System.out.println(stringCrate.unPackItems());
        System.out.println(stringCrate.peek());
        System.out.println(stringCrate.pop());
        System.out.println(stringCrate.peek());
    }
    public static void tryStreams() {
        List<String> names = List.of("Alice", "Bob", "Charlie", "Alex", "David");

        List<String> aNames = names.stream()
                .filter(n -> n.startsWith("A"))
                .map(String::toUpperCase)
                .toList();

        System.out.println(aNames);

        List<List<String>> nested = List.of(
                List.of("Alice", "Alex"),
                List.of("Bob", "Billy"),
                List.of("Charlie")
        );

        List<String> flatNest = nested.stream()
                .flatMap(nestedList -> nestedList.stream())
                .toList();

        Optional<String> result = findName("Alice", names);
        result.ifPresent(name -> System.out.println("Found " + name));

        Optional<String> joinNames = names.stream()
                .reduce((a, b) -> a + b);

        joinNames.ifPresent(System.out::println);

        String joinNamesThreeArgument = names.stream()
                .reduce("", (a, b) -> a + b);

        System.out.println((joinNamesThreeArgument));

        String joinNamesCollect = String.join(", ", names);

        System.out.println(joinNamesCollect);

        Map<Character, List<String>> namesGrouping = names.stream()
                .collect(Collectors.groupingBy(name -> name.charAt(0)));

        System.out.println(namesGrouping);

        long namesCount = names.stream()
                .filter(name -> name.charAt(0) == 'A')
                .count();
    }
    public static void tryFunctionals() {
        Supplier<String> lolSupplier = () -> "lel";
        System.out.println(lolSupplier.get());

        Consumer<String> spookeh = (word) -> System.out.println(word + " is spookeh!");
        spookeh.accept("your mom");

        Function<String, Integer> wordLength = String::length;
        System.out.println(wordLength.apply("banana"));

        Consumer<Pet> petMystifyer = pet -> System.out.println(pet.getName() + " is mystery!");
        Consumer<Pet> petCuddlerDiscriminate = pet -> {
            if (pet.getName().charAt(0) == 'B') {
                pet.cuddle();
            }
        };
        Consumer<Pet> petNameChecker = pet -> System.out.println(pet.getName().length());

        List<Pet> pets = List.of(new Dog("Clifford"), new Cat("Garfield"), new Cat("Biscuit"));

        forEachPet(pets, petCuddlerDiscriminate);
    }
    public static void tryPredicates() {
        List<Pet> pets = List.of(new Dog("Bob"), new Cat("Jin"), new Dog("Laser"));
        Predicate<Pet> petTester = pet -> pet.getName().length() > 3;
        Predicate<Pet>  petVowel = (pet) -> {
            String petName = pet.getName();
            int petNameLength = petName.length();
            String vowels = "aeiou";

            return vowels.contains(petName.substring(petNameLength - 1));
        };

        Function<Pet, String> petIdentifier = pet -> pet.getName() + " is a " + pet.getClass().getSimpleName();

        @FunctionalInterface
        interface PetTrainer<T, R> {
            R train(T Pet);
        }

        PetTrainer<Pet, String> trainer = pet -> pet.getName() + " said something funny.";

        System.out.println(pets.stream().filter((pet) -> false).map(Pet::getName).toList());
        System.out.println(pets.stream().filter(petVowel).map(Pet::getName).toList());
        System.out.println(pets.stream().map(petIdentifier).toList());
        pets.stream().map(pet -> trainer.train(pet)).forEach(System.out::println);
    }
    public static void tryConcurrency() {
        ExecutorService executor = Executors.newFixedThreadPool(4);

        for (int i = 0; i < 10; i++) {
            int taskId = i;

            executor.submit(() -> {
                System.out.println("Running task " + taskId + " on thread " + Thread.currentThread().getName());
                try {
                    Thread.sleep((1000));
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
        }

        executor.shutdown();
        try {
            executor.awaitTermination(5, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Task interrupted lol");
        }
        System.out.println("Tasks finished lol");
    }

    public static boolean isOdd () {
        return false;
    }

    public static Optional<String> findName(String name, List<String> list) {
        if (list.contains(name)) {
            return Optional.of(name);
        }
        else {
            return Optional.empty();
        }
    }
    public static void forEachPet(List<Pet> pets, Consumer<Pet> action) {
        for (Pet pet : pets) {
            action.accept(pet);
        }
    }
}