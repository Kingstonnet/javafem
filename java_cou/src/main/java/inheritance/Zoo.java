package inheritance;

public class Zoo {

    public static void main(String[] args) {
        DOg d=new DOg();
        //d.fetch();;
        //d.makesound();

        Animal d1=new DOg();
        d1.makesound();
        feed(d1);

        d1=new Cat();
        d1.makesound();
        feed(d1);
        ((Cat)d1).scratch();

    }

    public static void feed(Animal animal){
        if(animal  instanceof DOg){
            System.out.println("here dog food");
        }
        else if(animal instanceof Cat){
            System.out.println("here cat food");
        }

        if(animal  instanceof DOg sasha){
            System.out.println("here dog food");
            sasha.makesound();
        }
    }
}
