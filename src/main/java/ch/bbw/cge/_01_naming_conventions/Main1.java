package ch.bbw.cge._01_naming_conventions;

public class Main1 {

    public static void main(String[] args) {
        String learnerName = "Alex Morgan";
        int finishedTaskCount = 7;

        System.out.println(buildProgressText(learnerName, finishedTaskCount));
    }

    private static String buildProgressText(String learnerName, int finishedTaskCount) {
        return learnerName + " completed " + finishedTaskCount + " exercises.";
    }
}