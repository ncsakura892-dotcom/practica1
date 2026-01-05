//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Animal[] animals = {new Shark(), new Turtle(), new Eagle(), new Animal()};

        Shark[] sharks = new Shark[1];
        Turtle[] turtles = new Turtle[1];
        Eagle[] eagles = new Eagle[1];

        for (Animal a : animals) {


            if (a instanceof Shark) {
                ((Shark) a).attack();
                sharks[0] = (Shark) a;
            }
             else if (a instanceof Turtle) {
                ((Turtle) a).swim();
                turtles[0] = (Turtle) a;
            }
              else if (a instanceof Eagle) {
                ((Eagle) a).fly();
                eagles[0] = (Eagle) a;
            }
              System.out.println(a.getClass().getSimpleName());
        }
    }
}
