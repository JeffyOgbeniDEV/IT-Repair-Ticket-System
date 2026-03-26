package com.project.model;

public class Option {
    private static final String[] HARDWARE_OPTIONS = {"--------Select-------", "Laptop", "Desktop", "Printer", "Monitor"};
    private static final String[] LAPTOP_PROBLEMS = {"Won't turn on", "Slow performance", "Overheating", "Battery issues"};
    private static final String[] DESKTOP_PROBLEMS = {"No display", "Frequent crashes", "Peripheral not working", "Power supply issues"};
    private static final String[] PRINTER_PROBLEMS = {"Paper jam", "Low ink", "Connectivity issues", "Poor print quality"};
    private static final String[] MONITOR_PROBLEMS = {"No display", "Flickering screen", "Color distortion", "Dead pixels"};

    public static String[] getDesktopProblems() {
        return DESKTOP_PROBLEMS;
    }

    public static String[] getHardwareOptions() {
        return HARDWARE_OPTIONS;
    }

    public static String[] getLaptopProblems() {
        return LAPTOP_PROBLEMS;
    }

    public static String[] getMonitorProblems() {
        return MONITOR_PROBLEMS;
    }

    public static String[] getPrinterProblems() {
        return PRINTER_PROBLEMS;
    }
}
