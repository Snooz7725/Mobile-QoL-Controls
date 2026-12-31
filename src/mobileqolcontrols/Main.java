package mobileqolcontrols;

import arc.*;
import arc.util.*;
import mindustry.game.EventType.*;
import mindustry.mod.*;
import mindustry.ui.dialogs.*;
import mindustry.Vars;
import mindustry.input.MobileInput;

public class Main extends Mod{

    public Main(){
        Log.info("Loaded mobileqolcontrols.Main constructor.");

        //listen for game load event
        Events.on(ClientLoadEvent.class, e -> {
            //show dialog upon startup
            Time.runTask(10f, () -> {
                BaseDialog dialog = new BaseDialog("man");
                dialog.cont.add("Welcome").row();
                //mod sprites are prefixed with the mod name
                dialog.cont.image(Core.atlas.find("mobile-qol-ctrls-man")).pad(20f).row();
                dialog.cont.button("Ok", dialog::hide).size(100f, 50f);
                dialog.show();
            });
        });

        MobileInput input = new MobileQOLInput();
        Vars.control.setInput(input);
    }

    @Override
    public void loadContent(){
        Log.info("Loading some example content.");
    }

}