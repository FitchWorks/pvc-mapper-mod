package larrytllama.pvcmappermod.utils;

import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.blaze3d.platform.NativeImage;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.PlayerTabOverlay;
import net.minecraft.client.gui.components.toasts.Toast;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.resources.ResourceKey;
//? if <26.4 {
import net.minecraft.client.renderer.texture.DynamicTexture;
//?} else {
/*
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.client.renderer.texture.ExternalTextureProvider;
import net.minecraft.client.renderer.texture.TextureResources;
*/
//?}

public class CompatUtils {

    //? if >=26.4 {
    /*
    private static final Map<ResIdentifier, TextureResources> DYNAMIC_TEXTURES = new ConcurrentHashMap<>();
    */
    //?}

    public static Screen getScreen() {
        return getScreen(Minecraft.getInstance());
    }

    public static Screen getScreen(Minecraft mc) {
        //$ if >=26.2 'return mc.gui.screen();' else 'return mc.screen;'
        return mc.screen;
    }

    public static PlayerTabOverlay getTabList() {
        //$ if >=26.2 'return Minecraft.getInstance().gui.hud.getTabList();' else 'return Minecraft.getInstance().gui.getTabList();'
        return Minecraft.getInstance().gui.getTabList();
    }

    public static void setScreen(Screen screen) {
        setScreen(Minecraft.getInstance(), screen);
    }

    public static void setScreen(Minecraft mc, Screen screen) {
        //$ if >=26.2 'mc.gui.setScreen(screen);' else 'mc.setScreen(screen);'
        mc.setScreen(screen);
    }

    public static void addToast(Toast toast) {
        Minecraft mc = Minecraft.getInstance();
        //$ if >=26.2 'mc.gui.toastManager().addToast(toast);' else 'mc.getToastManager().addToast(toast);'
        mc.getToastManager().addToast(toast);
    }

    public static void setVisible(AbstractWidget widget, boolean visible) {
        //$ if >=26.4 'widget.setVisible(visible);' else 'widget.visible = visible;'
        widget.visible = visible;
    }

    public static void registerDynamicTexture(ResIdentifier id, String label, NativeImage image) {
        Minecraft mc = Minecraft.getInstance();
        //? if <26.4 {
        DynamicTexture dynamicTexture = new DynamicTexture(() -> label, image);
        mc.getTextureManager().register(id.get(), dynamicTexture);
        //?} else {
        /*
        TextureResources resources;
        try {
            resources = TextureResources.from2dImage(() -> label, image);
        } finally {
            image.close();
        }
        TextureResources previous = DYNAMIC_TEXTURES.put(id, resources);
        mc.getTextureManager().registerProvider(id.get(), new ExternalTextureProvider(resources));
        if (previous != null) {
            previous.close();
        }
        */
        //?}
    }

    public static void releaseDynamicTexture(ResIdentifier id) {
        Minecraft mc = Minecraft.getInstance();
        mc.getTextureManager().release(id.get());
        //? if >=26.4 {
        /*
        TextureResources resources = DYNAMIC_TEXTURES.remove(id);
        if (resources != null) {
            resources.close();
        }
        */
        //?}
    }

    public static ResIdentifier getIdentifier(ResourceKey<?> key) {
        //$ if >=1.21.11 'return ResIdentifier.of(key.identifier());' else 'return ResIdentifier.of(key.location());'
        return ResIdentifier.of(key.location());
    }

    public static KeyMapping registerKey(KeyMapping keyMapping) {
        //$ if >=26.1 'return net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper.registerKeyMapping(keyMapping);' else 'return net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper.registerKeyBinding(keyMapping);'
        return net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper.registerKeyBinding(keyMapping);
    }

    public static boolean isKeyDown(int key) {
        Minecraft mc = Minecraft.getInstance();
        //$ if >=26.3 'return InputConstants.isKeyDown(key);' else 'return InputConstants.isKeyDown(mc.getWindow(), key);'
        return InputConstants.isKeyDown(mc.getWindow(), key);
    }
}
