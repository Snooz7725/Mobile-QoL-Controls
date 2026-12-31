package mobileqolcontrols;

import arc.*;
import arc.util.*;
import mindustry.game.EventType.*;
import mindustry.mod.*;
import mindustry.ui.dialogs.*;
import mindustry.game.EventType.*;
import mindustry.input.MobileInput;
import mindustry.Vars;

public class Main extends Mod{
    public static MobileQOLInput input;
    public static boolean inputIsSet = false;

    public Main(){
        Log.info("[MobileQOLControls] Loaded mobileqolcontrols.Main constructor.");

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

            input = new MobileQOLInput();
        });

        Events.run(Trigger.update, () -> {
            if (Vars.clientLoaded && !inputIsSet) {
                Vars.control.setInput(input);
                inputIsSet = true;
                Log.info("[MobileQOLControls] Input-handler set.");
            }
        });

    }

    @Override
    public void loadContent(){
        Log.info("Loading some example content.");
    }

}