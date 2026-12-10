class FoodRatings {
    private Map<Food, String> foodToCuisineMap;
    private Map<String, List<Food>> cuisineList;
    public FoodRatings(String[] foods, String[] cuisines, int[] ratings) {
        foodToCuisineMap = new HashMap<>();
        cuisineList = new HashMap<>();
        for(int i = 0; i < foods.length; i++) {
            Food food = new Food(foods[i], ratings[i]);
            List<Food> foodsInCuisine = cuisineList.getOrDefault(cuisines[i], new ArrayList<>());
            foodsInCuisine.add(food);
            cuisineList.put(cuisines[i], foodsInCuisine);
            foodToCuisineMap.put(food, cuisines[i]);
        }
        // System.out.println(foodToCuisineMap);
    }
    public void changeRating(String food, int newRating) {
        // find which cuisine this food belongs to
        String cuisine = foodToCuisineMap.get(new Food(food, 0));
        // System.out.println("cuisine = " + cuisine);
        // find food in cuisine and update it
        List<Food> foodsInCuisine = cuisineList.get(cuisine);
        for(Food aFood : foodsInCuisine) {
            if(aFood.name.equals(food)) {
                aFood.rating = newRating;
            }
        }
    }
    public String highestRated(String cuisine) {
        // iterate through items in cuisine and find max
        int max = Integer.MIN_VALUE;
        String highestRatedFood = null;
        List<Food> foodsInCuisine = cuisineList.get(cuisine);
        for(Food aFood : foodsInCuisine) {
            if(max == aFood.rating) {
                // break ties
                if(highestRatedFood.compareTo(aFood.name) > 0) {
                    max = aFood.rating;
                    highestRatedFood = aFood.name;
                }
            } else if(max < aFood.rating) {
                max = aFood.rating;
                highestRatedFood = aFood.name;
            }
        }
        return highestRatedFood;
    }

    private class Food {
        String name;
        int rating;

        Food(String name, int rating) {
            this.name = name;
            this.rating = rating;
        }

        @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Food that = (Food) o;
        return Objects.equals(name, that.name);
    }

        @Override
        public int hashCode() {
        return Objects.hash(name);
    }

        @Override
        public String toString() {
            return "Food[name=[" + name + "], rating=[" + rating + "]]";
        }
    }
}
