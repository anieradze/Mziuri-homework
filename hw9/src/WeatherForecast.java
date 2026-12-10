public class WeatherForecast {
    private String cityName;
    private double windSpeed;
    private int rainPercentage;
    private boolean raining;
    private boolean cloudy;
    private boolean sunny;

    public WeatherForecast(String cityName, double windSpeed, int rainPercentage,
                           boolean raining, boolean cloudy, boolean sunny) {
        this.cityName = cityName;
        this.windSpeed = windSpeed;
        this.rainPercentage = rainPercentage;
        this.raining = raining;
        this.cloudy = cloudy;
        this.sunny = sunny;
    }

    public String getCityName() {
        return cityName;
    }

    public void setCityName(String cityName) {
        this.cityName = cityName;
    }

    public double getWindSpeed() {
        return windSpeed;
    }

    public void setWindSpeed(double windSpeed) {
        this.windSpeed = windSpeed;
    }

    public int getRainPercentage() {
        return rainPercentage;
    }

    public void setRainPercentage(int rainPercentage) {
        if (rainPercentage >= 0 && rainPercentage <= 100) {
            this.rainPercentage = rainPercentage;
        }
    }

    public boolean isRaining() {
        return raining;
    }

    public void setRaining(boolean raining) {
        this.raining = raining;
    }

    public boolean isCloudy() {
        return cloudy;
    }

    public void setCloudy(boolean cloudy) {
        this.cloudy = cloudy;
    }

    public boolean isSunny() {
        return sunny;
    }

    public void setSunny(boolean sunny) {
        this.sunny = sunny;
    }

    public void printForecast() {
        System.out.println("City: " + cityName);
        System.out.println("Wind speed: " + windSpeed + " km/h");
        System.out.println("Rain probability: " + rainPercentage + "%");
        System.out.println("Raining: " + raining);
        System.out.println("Cloudy: " + cloudy);
        System.out.println("Sunny: " + sunny);
    }

    public boolean shouldGoForWalk() {
        return !raining && !cloudy && windSpeed < 25;
    }
}