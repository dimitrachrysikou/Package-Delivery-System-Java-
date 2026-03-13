public class Package {
    private final String id;
    private double weight;

    public Package(String id, double weight){
        this.id=id;
        this.weight=weight;
    }

    public String getId(){
        return id;
    }

    public double getWeight(){
        return weight;
    }

    public void setWeight(double weight){
        this.weight=weight;
    }

    public double computeCost(){
        if(weight <=0){
            return 0;
        }
        else if(weight<=3){
            return 3.0;
        }
        else{
            return 3 + (0.7*(weight-3));
        }
    }

    @Override
    public String toString(){
        return id + " " + weight + " " + computeCost();
    }
}
