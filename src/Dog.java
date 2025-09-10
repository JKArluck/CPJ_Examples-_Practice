/**
 * Represents a basic dog.
 */
public class Dog {

    private String speech = "Woof!";
    private String name = "Bark Choy";


    //run
    //catch

    /**
     * Dog retrieves specified object
     * @param thing what was thrown to the dog
     * @return the object picked up by the dog
     */
    public Object fetch(Object thing){
        return thing;
    }

    /**
     * prints the dog's speech tp the console.
     */
    public void speak() {
        System.out.println(speech);
    }
}
