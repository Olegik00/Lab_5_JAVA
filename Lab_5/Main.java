package Lab_5;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        boolean flag = true;
        while (flag) {
            System.out.print("Выберите номер задания для просмотра, 0 - выход из программы: ");
            int UserChoice = scan.nextInt();
            scan.nextLine();
            switch (UserChoice) {
                case 0:
                    flag = false;
                    break;
                case 6:
                    runTournament(scan);
                    break;
                case 7:
                    DList<Integer, String> dList = new DList<>();

                    ArrayList<String> fruits = new ArrayList<>();
                    fruits.add("Яблоко");
                    fruits.add("Банан");

                    dList.add(1, fruits);
                    System.out.println(dList.getByValue(1));
                    break;

                case 8:
                    solveCoinChange(5, new int[]{1,2,3,5});
                    break;
                
                case 9:
                case 10:
                    int tableSize = 5;
                    HashFunction<String> hf = new PersonHashFunction(tableSize);
                    HashTable<Person, String> hashTable = new HashTable<>(tableSize, hf);

                    Person p1 = new Person("Иванов", 25, "+7-900-111-22-33");
                    Person p2 = new Person("Лобанов", 30, "+7-900-444-55-66");
                    Person p3 = new Person("Балонов", 22, "+7-900-777-88-99"); // коллизия с Лобановым!

                    hashTable.add(p1.getLastName(), p1);
                    hashTable.add(p2.getLastName(), p2);
                    hashTable.add(p3.getLastName(), p3);

                    hashTable.printTable();

                    System.out.println("\nПоиск 'Балонов': " + hashTable.find("Балонов"));
                    System.out.println("Поиск 'Сидоров': " + hashTable.find("Сидоров"));
                    break;

                default:
                    System.out.println("Такого задания нет.");
            }
        }
        scan.close();
    }

    private static void runTournament(Scanner scan) {
        System.out.print("Введите количество команд N (степень двойки, например 4, 8, 16): ");
        int n = scan.nextInt();
        scan.nextLine();

        if (n < 2 || (n & (n - 1)) != 0) {
            System.out.println("Недопустимое значение N! Установлено значение по умолчанию: 8.");
            n = 8;
        }

        Bag teamBag = new Bag(n);
        for (int i = 1; i <= n; i++) {
            teamBag.AddItem("Команда " + i);
        }

        GenericPairBag<String, String> pairBag = new GenericPairBag<>();

        int round = 1;
        while (teamBag.getSize() > 1) {
            System.out.println("\n=== Раунд " + round + " (команд в игре: " + teamBag.getSize() + ") ===");

            while (teamBag.getSize() > 0) {
                String team1 = (String) teamBag.DeleteItem();
                String team2 = (String) teamBag.DeleteItem();
                pairBag.addPair(Pair.make_pair(team1, team2));
            }

            while (pairBag.getSize() > 0) {
                Pair<String, String> match = pairBag.deletePair();
                System.out.println("Матч: [1] " + match.getFirst() + " vs [2] " + match.getSecond());
                
                int winnerChoice = 0;
                while (winnerChoice != 1 && winnerChoice != 2) {
                    System.out.print("Кто победил? (введите 1 или 2): ");
                    if (scan.hasNextInt()) {
                        winnerChoice = scan.nextInt();
                        scan.nextLine();
                    } else {
                        scan.nextLine();
                    }
                }

                String winner = (winnerChoice == 1) ? match.getFirst() : match.getSecond();
                System.out.println("Победитель: " + winner + "\n");

                teamBag.AddItem(winner);
            }
            round++;
        }

        String champion = (String) teamBag.DeleteItem();
        System.out.println("Победитель всего турнира: " + champion + "!\n");
    }

    private static void solveCoinChange(int targetSum, int[] coins) {
        DList<Integer, ArrayList<Integer>> dp = new DList<>();

        ArrayList<ArrayList<Integer>> zeroList = new ArrayList<>();
        zeroList.add(new ArrayList<>());
        dp.add(0, zeroList);

        for (int s = 1; s <= targetSum; s++) {
            int minCoins = Integer.MAX_VALUE;
            ArrayList<ArrayList<Integer>> bestCombinations = new ArrayList<>();

            for (int coin : coins) {
                if (s - coin >= 0) {
                    ArrayList<ArrayList<Integer>> prevCombos = dp.getByValue(s - coin);
                    if (prevCombos != null && !prevCombos.isEmpty()) {
                        int currentCount = prevCombos.get(0).size() + 1;

                        if (currentCount < minCoins) {
                            minCoins = currentCount;
                            bestCombinations.clear();
                        }

                        if (currentCount == minCoins) {
                            for (ArrayList<Integer> prev : prevCombos) {
                                ArrayList<Integer> newCombo = new ArrayList<>(prev);
                                newCombo.add(coin);
                                java.util.Collections.sort(newCombo);
                                if (!bestCombinations.contains(newCombo)) {
                                    bestCombinations.add(newCombo);
                                }
                            }
                        }
                    }
                }
            }
            dp.add(s, bestCombinations);
        }

        ArrayList<ArrayList<Integer>> result = dp.getByValue(targetSum);
        System.out.println("Сумма: " + targetSum + " | Монеты: " + java.util.Arrays.toString(coins));
        if (result == null || result.isEmpty()) {
            System.out.println("Невозможно выдать данную сумму.\n");
        } 
        else {
            System.out.println("Минимальное количество монет: " + result.get(0).size());
            System.out.println("Все оптимальные комбинации: " + result + "\n");
        }
    }

}