public class Entity {



    public String Tag;
    public boolean Destroyable;

    public boolean isDestroyable() {
        return Destroyable;
    }

    public Entity(String Tag,boolean Destroyable) {
        this.Tag = Tag;
        this.Destroyable = Destroyable;
    }
    public String getTag() {
        return Tag;
    }

    @Override
    public String toString() {
        return Tag;
    }
   public Entity(){

   }
}
