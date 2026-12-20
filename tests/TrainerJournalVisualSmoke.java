import com.badlogic.gdx.*;
import com.badlogic.gdx.backends.lwjgl3.*;
import com.badlogic.gdx.graphics.*;
import com.badlogic.gdx.graphics.g2d.*;
import com.badlogic.gdx.graphics.glutils.*;
import com.badlogic.gdx.utils.ScreenUtils;
import java.io.File;
import java.lang.reflect.*;
import java.time.Instant;
import java.util.*;

/** Offscreen .223 Trainer Card/Journal fixture; args: outputPrefix bakedFolder [width height]. */
public class TrainerJournalVisualSmoke extends ApplicationAdapter {
    static String out, baked; static int w=1280,h=800; static Throwable failure;
    static Class<?> c(String name) throws Exception { return Class.forName("com.monmmo.client."+name); }
    static Object rect(float x,float y,float width,float height) throws Exception { return c("z.l.a").getConstructor(float.class,float.class,float.class,float.class).newInstance(x,y,width,height); }
    static void field(Object target,String name,Object value) throws Exception { Field f=target.getClass().getDeclaredField(name);f.setAccessible(true);f.set(target,value); }
    public static void main(String[] args) {
        out=args[0];baked=args[1];if(args.length>3){w=Integer.parseInt(args[2]);h=Integer.parseInt(args[3]);}
        Lwjgl3ApplicationConfiguration cfg=new Lwjgl3ApplicationConfiguration();cfg.setWindowedMode(w,h);cfg.setInitialVisible(false);cfg.disableAudio(true);
        new Lwjgl3Application(new TrainerJournalVisualSmoke(),cfg);
        if(failure!=null)throw new RuntimeException(failure);
    }
    public void create(){try{run();}catch(Throwable t){failure=t;t.printStackTrace();}Gdx.app.exit();}
    void run() throws Exception {
        Object tables=c("z.m").getConstructor(File.class).newInstance(new File(baked,"ui"));
        Object theme=c("z.bs").getConstructor().newInstance();
        Object trainer=c("z.l.an").getConstructor().newInstance();
        field(trainer,"c","Athena");field(trainer,"d",36864L);field(trainer,"e",4);field(trainer,"g",72068);field(trainer,"o",1085);
        for(int i=0;i<16;i++) c("z.l.an").getMethod("a",int.class,int.class,int.class).invoke(trainer,4,1361+i,1);
        for(int i=0;i<5;i++) c("z.l.an").getMethod("a",int.class,int.class,int.class).invoke(trainer,0,2080+i,1);
        field(trainer,"m",4968L);field(trainer,"n",0L);
        Object dex=c("ab.cs").getConstructor().newInstance();field(dex,"d",206);field(dex,"e",50);
        Object journal=c("a.b").getConstructor().newInstance();
        Class<?> scope=c("a.h"), rarity=c("a.i"), art=c("a.a"), entry=c("a.d");
        Object character=scope.getField("b").get(null); Object common=rarity.getField("b").get(null);
        Object artwork=art.getConstructor().newInstance();
        ArrayList<Object> entries=new ArrayList<>();
        String[] names={"First Catch","First Shiny","Pokedex 10","Pokedex 50","Pokedex 151","First Badge","Kanto Badges","Johto Badges","Hoenn Badges","Sinnoh Badges","Champion: Kanto","Champion: Johto","Champion: Hoenn","Champion: Sinnoh","First Trade","First Evolution","Collector","Catcher","Hidden Talent","Kanto Pokedex","Shiny Kanto Pokedex","Legends of Kanto","Shiny Legends of Kanto","Johto Pokedex","Shiny Johto Pokedex","Legends of Johto","Shiny Legends of Johto","Hoenn Pokedex"};
        Constructor<?> ek=entry.getConstructors()[0];
        for(int i=0;i<names.length;i++) {
            String desc=i==0?"Caught your very first wild Pok\u00e9mon on Route 1.":"Complete this milestone to earn the achievement.";
            boolean unlocked=i!=19&&i!=23&&i!=27;
            Long progress=null;
            if(i==4) progress=124L; else if(i==19) progress=64L; else if(i==23) progress=45L; else if(i==27) progress=32L; else if(i==17) progress=1L;
            Integer threshold=null;
            if(i==4) threshold=151; else if(i==19||i==23||i==27) threshold=100; else if(i==17) threshold=1;
            entries.add(ek.newInstance("fixture-"+i,names[i],desc,"Catching",common,"",unlocked,Instant.parse("2026-12-04T00:00:00Z"),"Athena",progress,threshold,artwork));
        }
        Object data=c("a.e").getConstructors()[0].newInstance("fixture",character,false,"",13,101,entries,null,null);
        Field loaded=c("a.b").getDeclaredField("i");loaded.setAccessible(true);
        ((Map)loaded.get(journal)).put(character,data);
        field(journal,"d",character);
        Object screen=c("z.g.do").getConstructors()[0].newInstance(trainer,dex,tables,theme,journal);
        Object metrics=c("z.g.dd").getConstructor().newInstance();
        Object groups=c("z.g.aq").getConstructor(List.class).newInstance(Collections.emptyList());
        Object context=c("z.g.dw").getConstructor(c("z.g.aq"),c("z.g.dd")).newInstance(groups,metrics);
        SpriteBatch batch=new SpriteBatch();ShapeRenderer shapes=new ShapeRenderer();BitmapFont font=new BitmapFont();
        OrthographicCamera cam=new OrthographicCamera();cam.setToOrtho(false,w,h);cam.update();
        for(int pass=0;pass<2;pass++) {
            FrameBuffer fb=new FrameBuffer(Pixmap.Format.RGBA8888,w,h,false);fb.begin();ScreenUtils.clear(.14f,.22f,.19f,1f);
            Object draw=c("z.l").getConstructor(BitmapFont.class).newInstance(font);Object area=rect(30,30,w-60,h-60);
            field(screen,"g",c("z.c$b").getField(pass==0?"a":"b").get(null));
            c("z.g.do").getMethod("a",c("z.l"),c("z.l.a"),c("z.g.dw")).invoke(screen,draw,area,context);
            c("z.l").getMethod("a",ShapeRenderer.class,SpriteBatch.class,OrthographicCamera.class).invoke(draw,shapes,batch,cam);
            Pixmap p=Pixmap.createFromFrameBuffer(0,0,w,h);fb.end();PixmapIO.writePNG(Gdx.files.absolute(out+(pass==0?"-trainer":"-journal")+".png"),p,0,true);p.dispose();fb.dispose();
        }
        System.out.println("TRAINER_JOURNAL_VISUAL_SMOKE_OK");
    }
}
