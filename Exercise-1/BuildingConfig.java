class BuildingConfig {
    private static BuildingConfig instance;
    private String buildingName;
    private BuildingConfig(){}
    public static synchronized BuildingConfig getInstance(){
        if(instance==null) instance = new BuildingConfig();
        return instance;
    }
    public void setName(String name){ this.buildingName = name; }
    public String getName(){ return buildingName; }
}
class SingletonExample {
    public static void main(String[] args){
        BuildingConfig.getInstance().setName("SmartOffice HQ");
        System.out.println("Building: " + BuildingConfig.getInstance().getName());
    }
}
