public class InsuredPackage extends Package{

    public InsuredPackage(String id, double weight){
        super(id,weight);
    }

    @Override
    public double  computeCost(){
        if(super.computeCost() <= 5){
            return super.computeCost() + 2;
        }
        else if (super.computeCost() > 5 && super.computeCost() < 10 ){
            return super.computeCost() + 3;
        }
        else{
            return super.computeCost() + 5;
        }
    }

}
