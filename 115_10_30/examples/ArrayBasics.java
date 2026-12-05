import java.util.Scanner;

public class ArrayBasics {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        runMission(input, 20, 0);
        input.close();
    }

    static void runMission(Scanner input, int energy, int samples) {
        int actionCount = 0;
        boolean running = true;

        showDashboard(energy, samples, actionCount);

        while (running && energy > 0 && samples < 5) {
            System.out.println("1 Explore | 2 Scan | 3 Charge | 0 Return");
            int command = input.nextInt();

            switch (command) {
                case 1:
                    if (energy >= 6) {
                        energy -= 6;
                        samples += 2;
                        actionCount++;
                        System.out.println("Explore success");
                    } else {
                        System.out.println("Not enough energy");
                    }
                    break;

                case 2:
                    if (energy >= 2) {
                        energy -= 2;
                        samples += 1;
                        actionCount++;
                        System.out.println("Scan success");
                    } else {
                        System.out.println("Not enough energy");
                    }
                    break;

                case 3:
                    if (energy < 20) {
                        energy += 5;
                        if (energy > 20) {
                            energy = 20;
                        }
                        actionCount++;
                        System.out.println("Charge success");
                    } else {
                        System.out.println("Battery already full");
                    }
                    break;

                case 0:
                    running = false;
                    System.out.println("Return to base");
                    break;

                default:
                    System.out.println("Unknown command");
                    break;
            }

            showDashboard(energy, samples, actionCount);
        }

        if (samples >= 5) {
            System.out.println("SUCCESS");
        } else if (energy == 0) {
            System.out.println("EXHAUSTED");
        } else {
            System.out.println("RETURNED");
        }
    }

    static double calculateBatteryPercent(int energy) {
        return energy / 20.0 * 100;
    }

    static void showDashboard(int energy, int samples, int actionCount) {
        System.out.println("energy=" + energy + ", samples=" + samples
                + ", actionCount=" + actionCount
                + ", battery=" + calculateBatteryPercent(energy));
    }
}
