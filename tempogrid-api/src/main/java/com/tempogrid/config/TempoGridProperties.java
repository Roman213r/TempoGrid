package com.tempogrid.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "tempogrid")
public class TempoGridProperties {

    private final Resources resources = new Resources();
    private final Tempo tempo = new Tempo();

    public Resources getResources() {
        return resources;
    }

    public Tempo getTempo() {
        return tempo;
    }

    public static class Resources {
        private double totalCapacity = 100;

        public double getTotalCapacity() {
            return totalCapacity;
        }

        public void setTotalCapacity(double totalCapacity) {
            this.totalCapacity = totalCapacity;
        }
    }

    public static class Tempo {
        private double targetThroughputPerMinute = 60;
        private int windowSeconds = 60;

        public double getTargetThroughputPerMinute() {
            return targetThroughputPerMinute;
        }

        public void setTargetThroughputPerMinute(double targetThroughputPerMinute) {
            this.targetThroughputPerMinute = targetThroughputPerMinute;
        }

        public int getWindowSeconds() {
            return windowSeconds;
        }

        public void setWindowSeconds(int windowSeconds) {
            this.windowSeconds = windowSeconds;
        }
    }
}