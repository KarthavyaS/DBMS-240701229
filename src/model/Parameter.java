package src.model;

public class Parameter {
    private int parameterId;
    private String name;

    public int getParameterId(){
        return parameterId;
    }
    public void setParameterId(int parameterId){
        this.parameterId=parameterId;

    }

    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name=name;
    }
}
