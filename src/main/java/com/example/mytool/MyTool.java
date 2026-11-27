package com.example.mytool;

import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;

/**
 * はじめての mod キットの見本：今いる場所の座標を、画面の左上に出す。
 *
 * <p>自作ツールサーバーのツールは「ゲーム（クライアント）に入れる mod」なので、dist = Dist.CLIENT にしている。
 * ここを書きかえて、自分のツールにしていこう。
 */
@Mod(value = MyTool.MOD_ID, dist = Dist.CLIENT)
public final class MyTool {
    /** gradle.properties の mod_id と同じにする */
    public static final String MOD_ID = "mytool";

    public MyTool(IEventBus modBus) {
        // 画面（HUD）に「層」を1枚足す。ほかの表示のいちばん上に描く
        modBus.addListener(RegisterGuiLayersEvent.class, event -> event.registerAboveAll(
                ResourceLocation.fromNamespaceAndPath(MOD_ID, "coords"), MyTool::drawCoords));
    }

    /** 毎フレーム呼ばれる。ここで文字や絵を描く */
    private static void drawCoords(GuiGraphics graphics, DeltaTracker delta) {
        Minecraft mc = Minecraft.getInstance();
        // ワールドに入っていない、または F1 で表示を消しているときは描かない
        if (mc.player == null || mc.options.hideGui) {
            return;
        }
        BlockPos pos = mc.player.blockPosition();
        String text = "X: " + pos.getX() + "  Y: " + pos.getY() + "  Z: " + pos.getZ();
        // (4, 4) は左上からの位置、0xFFFFFF は白、true は影をつける
        graphics.drawString(mc.font, text, 4, 4, 0xFFFFFF, true);
    }
}
