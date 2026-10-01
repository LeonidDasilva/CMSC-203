/*
 * Class: CMSC203 
 * Instructor: Prof. Eivav
 * Description: Grade Calculator that reads course grading configuration and student scores, 
  		computes a final  average and letter grade, and writes a summary report to a file. 
 * Due: 09/14/2026
 * Platform/compiler: Eclipse
 * I pledge that I have completed the programming assignment 
  independently. I have not copied the code from a student or   * any source. I have not given my code to any student.
 * Print your Name here: Leonid Dasilva
*/

import java.util.Scanner;
import java.io.*;


public class GradeCalculator {

    public static void main(String[] args) throws IOException {

        Scanner sc = new Scanner(System.in);
        Scanner inputFile = new Scanner(new File("grades_input.txt"));

        String firstName = inputFile.nextLine();
        String lastName = inputFile.nextLine();

        
        // Declare the default configuration
        String course = "CMSC203";
        int categoryAmount = 3;

        double avgFinal = 0;
        String grade = "";
        String finalGrade = "";

        System.out.println("Student: " + firstName + " " + lastName);
        System.out.println("Course: " + course);
        System.out.println("Category Results:");

        
        
        for (int i = 0; i < categoryAmount; i++) {

            String categoryName = "";
            int categoryWeight = 0;

            
            //  category configuration
            if (i == 0) {
            	
                categoryName = "Projects";
                categoryWeight = 40;
            }
            else if (i == 1) {
            	
                categoryName = "Quizzes";
                categoryWeight = 30;
            }
            else if (i == 2) {
            	
                categoryName = "Exams";
                categoryWeight = 30;
            }

            
            String inputCategory = inputFile.next();
            int numberScores = inputFile.nextInt();
            
            double scoreTotal = 0;
            
            // Loops  scores
            for (int j = 0; j < numberScores; j++) {
            	
                double score = inputFile.nextDouble();
                if (score >= 0 && score <= 100) {
                	
                    scoreTotal = scoreTotal + score;
                }
            }


            double categoryAverage = 0;

            
            
            if (numberScores > 0) {
            	
                categoryAverage = scoreTotal / numberScores;
            }

            
           
            // Validate cat name
            if (categoryName.equals(inputCategory)) {
            	
                avgFinal = avgFinal + (categoryAverage * categoryWeight / 100.0);

                System.out.println(categoryName + " ( " + categoryWeight + "% ): average = " + categoryAverage);
            }
            else {
            	
                System.out.println("Error: Category doesn't match.");
            }
        }

        
        
        
        if (avgFinal >= 90) {
        	
            grade = "A";
        }
        else if (avgFinal >= 80) {
        	
            grade = "B";
        }
        else if (avgFinal >= 70) {
        	
            grade = "C";
        }
        else if (avgFinal >= 60) {
        	
            grade = "D";
        }
        else {
        	
            grade = "F";
        }

        
        System.out.print("Use +/- grading? (Y/N): ");
        String selection = sc.nextLine();

        
        
        while (!selection.equalsIgnoreCase("Y") &&  !selection.equalsIgnoreCase("N")) {

            System.out.println("Invalid input.");
            System.out.print("Use +/- grading? (Y/N): ");
            selection = sc.nextLine();
        }

        
        finalGrade = grade;

        
        if (selection.equalsIgnoreCase("Y")) {

            if (grade.equals("A")) {
            	
                if (avgFinal >= 98) {
                	
                    finalGrade = "A+";
                }
                else if (avgFinal < 92) {
                	
                    finalGrade = "A-";
                }
            }
            else if (grade.equals("B")) {
            	
                if (avgFinal >= 88) {
                    finalGrade = "B+";
                }
                else if (avgFinal < 82) {
                	
                    finalGrade = "B-";
                }
            }
            else if (grade.equals("C")) {
            	
                if (avgFinal >= 78) {
                	
                    finalGrade = "C+";
                }
                else if (avgFinal < 72) {
                	
                    finalGrade = "C-";
                }
            }
            else if (grade.equals("D")) {
            	
                if (avgFinal >= 68) {
                	
                    finalGrade = "D+";
                }
                else if (avgFinal < 62) {
                	
                    finalGrade = "D-";
                }
            }
        }

        System.out.println("Overall numeric average: " + avgFinal);
        System.out.println("Grade: " + grade);
        System.out.println("Final grade: " + finalGrade);

        
        PrintWriter outputFile = new PrintWriter("grades_report.txt");

        // write everything to the file
        outputFile.println("Course: " + course);
        outputFile.println("Student: " + firstName + " " + lastName);
        outputFile.println("Overall average: " + avgFinal);
        outputFile.println("Base letter grade: " + grade);
        outputFile.println("Final letter grade: " + finalGrade);
        outputFile.println("Default configuration used: Yes");

        outputFile.close();
        inputFile.close();
        sc.close();
        
        
    }
    
}