public class Nutrition {

    public static void main(String[] args) {

        NutritionFacts cocaCola = new NutritionFacts.Builder(245, 8)
                .calories(100).sodium(35).carbohydrate(27).build();

        System.out.println(cocaCola);


    }
    
       
}
