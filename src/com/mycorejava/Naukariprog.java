package com.mycorejava;

import java.util.Scanner;

public class Naukariprog {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your name:");
        String name = sc.nextLine();

        System.out.println("Hello Mr/Ms " + name);

        System.out.println("Enter your year of passed out:");
        int yop = sc.nextInt();

        if (yop >= 2025 && yop <= 2027) {

            System.out.println("Okay!! Let's continue");

            System.out.println("Enter your CGPA:");
            double cgpa = sc.nextDouble();

            if (cgpa >= 6 && cgpa <= 10) {

                System.out.println("Great!! Move to next...");

                System.out.println("Are you a fresher? (true/false):");
                boolean fresher = sc.nextBoolean();

                if (fresher) {

                    System.out.println("Good! We are looking for a fresher.");

                    System.out.println("What skill do you have?");

                    sc.nextLine(); 
                    String skill = sc.nextLine();

                    String requiredSkill = "java";

                    if (skill.trim().equalsIgnoreCase(requiredSkill)) {

                        System.out.println("Great!!! Continue!!");

                        System.out.println("How much annual salary do you expect (in rupees)?");
                        double lpa = sc.nextDouble();

                        if (lpa >= 300000 && lpa <= 600000) {

                            System.out.println("Congrats!! You are eligible to apply!");

                        } else {

                            System.out.println("Sorry!! Your expected salary is outside our range.");
                        }

                    } else {

                        System.out.println("Sorry!! We are looking for a Java-skilled fresher.");
                    }

                } else {

                    System.out.println("Sorry!! We need a fresher.");
                }

            } else {

                System.out.println("Sorry!! Your CGPA does not meet our requirements.");
            }

        } else {

            System.out.println("Sorry!! We are looking for candidates who passed out between 2025 and 2027.");
        }

        sc.close();
    }
}