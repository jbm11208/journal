package dev.jbm11208.talkTown;

import dev.jbm11208.talkTown.commands.TownBoardCommand;
import dev.jbm11208.talkTown.listeners.TownBoardListener;
import dev.jbm11208.talkTown.storage.TownBoardStorage;
import dev.jbm11208.talkTown.towns.TownMessageBoard;
import io.papermc.paper.plugin.lifecycle.event.types.LifecycleEvents;
import org.bukkit.plugin.java.JavaPlugin;
import com.alessiodp.parties.api.Parties;
import com.alessiodp.parties.api.interfaces.PartiesAPI;

import java.sql.SQLException;


public final class TalkTown extends JavaPlugin {
    public static TalkTown instance;
    private TownMessageBoard townMessageBoard;
    private TownBoardStorage townBoardStorage;

    @Override
    public void onEnable() {
        instance = this;

        this.getServer().getPluginManager().registerEvents(new TownBoardListener(), this);
        getLifecycleManager().registerEventHandler(LifecycleEvents.COMMANDS, event -> {
            event.registrar().register(new TownBoardCommand(this).build());
        });

        PartiesAPI partiesAPI = Parties.getApi();
        townBoardStorage = new TownBoardStorage(this);

        townMessageBoard = new TownMessageBoard(
                this,
                partiesAPI,
                townBoardStorage
        );

        try {
            townBoardStorage.initialize();
            getLogger().info("Town board database initialized.");
        } catch (Exception e) {
            getLogger().severe("Failed to initialize town board database!");
            e.printStackTrace();
            getServer().getPluginManager().disablePlugin(this);
            return;
        }
        getLogger().info("Talk of the Town was enabled");
    }

    @Override
    public void onDisable() {
        if (townBoardStorage != null) {
            try {
                townBoardStorage.close();
            } catch (SQLException e) {
                getLogger().severe("Failed to close town board database!");
                e.printStackTrace();
            }
        }
        getLogger().info("Talk of the Town was disabled");
    }

    public TownMessageBoard getTownMessageBoard() {
        return townMessageBoard;
    }
}
