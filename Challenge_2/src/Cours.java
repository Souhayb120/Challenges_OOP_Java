public class Cours {
    int id  ;
    String title;
    String description;
     static int counter = 1;
    public Cours( String title , String description){

        this.id = counter++ ;
        this.title = title;
        this.description = description;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return "Cours{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", description='" + description + '\'' +

                '}';
    }
}
