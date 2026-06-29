abstract class Item{
    private static int identificationNum = 0;
    private String title;
    private int copies;

    public Item(String title , int copies){
        identificationNum++;
        this.title = title;
        this.copies = copies;
    }

    public int getIdentificatioNnum(){
        return identificationNum;
    }

    public String getTitle(){
        return title;
    }

    public int getCopies(){
        return copies;
    }

    
}