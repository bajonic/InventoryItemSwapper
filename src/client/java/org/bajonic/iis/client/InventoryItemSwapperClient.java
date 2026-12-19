package org.bajonic.iis.client;

import com.mojang.authlib.minecraft.client.MinecraftClient;
import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.world.inventory.ContainerInput;
import org.bajonic.iis.InventoryItemSwapper;
import org.lwjgl.glfw.GLFW;

public class InventoryItemSwapperClient implements ClientModInitializer {
	private static KeyMapping keyBinding;
	private static KeyMapping keyBinding2;
	private static KeyMapping keyBinding3;
	private static KeyMapping keyBinding4;
	private static KeyMapping keyBinding5;
	private static KeyMapping keyBinding6;
	private static KeyMapping keyBinding7;
	private static KeyMapping keyBinding8;
	private static KeyMapping keyBinding9;
	private static KeyMapping keyBinding10;
	private static KeyMapping keyBinding11;
	private static KeyMapping keyBinding12;
	private static KeyMapping keyBinding13;
	private static KeyMapping keyBinding14;
	private static KeyMapping keyBinding15;
	private static KeyMapping keyBinding16;
	private static KeyMapping keyBinding17;
	private static KeyMapping keyBinding18;
	private static KeyMapping keyBinding19;
	private static KeyMapping keyBinding20;
	private static KeyMapping keyBinding21;
	private static KeyMapping keyBinding22;
	private static KeyMapping keyBinding23;
	private static KeyMapping keyBinding24;
	private static KeyMapping keyBinding25;
	private static KeyMapping keyBinding26;
	private static KeyMapping keyBinding27;
	private static KeyMapping keyBinding28;
	private static KeyMapping keyBinding29;
	private static KeyMapping keyBinding30;
	private static KeyMapping keyBinding31;
	private static KeyMapping keyBinding32;
	private static KeyMapping keyBinding33;
	private static KeyMapping keyBinding34;
	private static KeyMapping keyBinding35;
	private static KeyMapping keyBinding36;
	private static final KeyMapping.Category CATEGORY = KeyMapping.Category.register(InventoryItemSwapper.id("inventory"));

	@Override
	public void onInitializeClient() {
		keyBinding = KeyMappingHelper.registerKeyMapping(new KeyMapping(
				"key.iss.inv1x1",
				InputConstants.Type.KEYSYM,
				GLFW.GLFW_KEY_UNKNOWN,
				CATEGORY
		));

		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			while (keyBinding.consumeClick()) {
				if (client.player == null) return;
				int row = 1;
				int slot = 1;


				int finalnum = row * 9 + slot - 1;
                assert Minecraft.getInstance().gameMode != null;
                Minecraft.getInstance().gameMode.handleContainerInput(client.player.inventoryMenu.containerId, finalnum, client.player.getInventory().getSelectedSlot(), ContainerInput.SWAP, client.player);
			}
		});


		keyBinding2 = KeyMappingHelper.registerKeyMapping(new KeyMapping(
				"key.iss.inv1x2",
				InputConstants.Type.KEYSYM,
				GLFW.GLFW_KEY_UNKNOWN,
				CATEGORY
		));

		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			while (keyBinding.consumeClick()) {
				if (client.player == null) return;
				int row = 1;
				int slot = 2;


				int finalnum = row * 9 + slot - 1;
                assert Minecraft.getInstance().gameMode != null;
                Minecraft.getInstance().gameMode.handleContainerInput(client.player.inventoryMenu.containerId, finalnum, client.player.getInventory().getSelectedSlot(), ContainerInput.SWAP, client.player);
			}
		});
		keyBinding3 = KeyMappingHelper.registerKeyMapping(new KeyMapping(
				"key.iss.inv1x3",
				InputConstants.Type.KEYSYM,
				GLFW.GLFW_KEY_UNKNOWN,
				CATEGORY
		));

		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			while (keyBinding.consumeClick()) {
				if (client.player == null) return;
				int row = 1;
				int slot = 3;


				int finalnum = row * 9 + slot - 1;
                assert Minecraft.getInstance().gameMode != null;
                Minecraft.getInstance().gameMode.handleContainerInput(client.player.inventoryMenu.containerId, finalnum, client.player.getInventory().getSelectedSlot(), ContainerInput.SWAP, client.player);
			}
		});
		keyBinding4 = KeyMappingHelper.registerKeyMapping(new KeyMapping(
				"key.iss.inv1x4",
				InputConstants.Type.KEYSYM,
				GLFW.GLFW_KEY_UNKNOWN,
				CATEGORY
		));

		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			while (keyBinding.consumeClick()) {
				if (client.player == null) return;
				int row = 1;
				int slot = 4;


				int finalnum = row * 9 + slot - 1;
                assert Minecraft.getInstance().gameMode != null;
                Minecraft.getInstance().gameMode.handleContainerInput(client.player.inventoryMenu.containerId, finalnum, client.player.getInventory().getSelectedSlot(), ContainerInput.SWAP, client.player);
			}
		});
		keyBinding5 = KeyMappingHelper.registerKeyMapping(new KeyMapping(
				"key.iss.inv1x5",
				InputConstants.Type.KEYSYM,
				GLFW.GLFW_KEY_UNKNOWN,
				CATEGORY
		));

		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			while (keyBinding.consumeClick()) {
				if (client.player == null) return;
				int row = 1;
				int slot = 5;


				int finalnum = row * 9 + slot - 1;
                assert Minecraft.getInstance().gameMode != null;
                Minecraft.getInstance().gameMode.handleContainerInput(client.player.inventoryMenu.containerId, finalnum, client.player.getInventory().getSelectedSlot(), ContainerInput.SWAP, client.player);
			}
		});
		keyBinding6 = KeyMappingHelper.registerKeyMapping(new KeyMapping(
				"key.iss.inv1x6",
				InputConstants.Type.KEYSYM,
				GLFW.GLFW_KEY_UNKNOWN,
				CATEGORY
		));

		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			while (keyBinding.consumeClick()) {
				if (client.player == null) return;
				int row = 1;
				int slot = 6;


				int finalnum = row * 9 + slot - 1;
                assert Minecraft.getInstance().gameMode != null;
                Minecraft.getInstance().gameMode.handleContainerInput(client.player.inventoryMenu.containerId, finalnum, client.player.getInventory().getSelectedSlot(), ContainerInput.SWAP, client.player);
			}
		});
		keyBinding7 = KeyMappingHelper.registerKeyMapping(new KeyMapping(
				"key.iss.inv1x7",
				InputConstants.Type.KEYSYM,
				GLFW.GLFW_KEY_UNKNOWN,
				CATEGORY
		));

		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			while (keyBinding.consumeClick()) {
				if (client.player == null) return;
				int row = 1;
				int slot = 7;


				int finalnum = row * 9 + slot - 1;
                assert Minecraft.getInstance().gameMode != null;
                Minecraft.getInstance().gameMode.handleContainerInput(client.player.inventoryMenu.containerId, finalnum, client.player.getInventory().getSelectedSlot(), ContainerInput.SWAP, client.player);
			}
		});
		keyBinding8 = KeyMappingHelper.registerKeyMapping(new KeyMapping(
				"key.iss.inv1x8",
				InputConstants.Type.KEYSYM,
				GLFW.GLFW_KEY_UNKNOWN,
				CATEGORY
		));

		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			while (keyBinding.consumeClick()) {
				if (client.player == null) return;
				int row = 1;
				int slot = 8;


				int finalnum = row * 9 + slot - 1;
                assert Minecraft.getInstance().gameMode != null;
                Minecraft.getInstance().gameMode.handleContainerInput(client.player.inventoryMenu.containerId, finalnum, client.player.getInventory().getSelectedSlot(), ContainerInput.SWAP, client.player);
			}
		});
		keyBinding9 = KeyMappingHelper.registerKeyMapping(new KeyMapping(
				"key.iss.inv1x9",
				InputConstants.Type.KEYSYM,
				GLFW.GLFW_KEY_UNKNOWN,
				CATEGORY
		));

		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			while (keyBinding.consumeClick()) {
				if (client.player == null) return;
				int row = 1;
				int slot = 9;


				int finalnum = row * 9 + slot - 1;
                assert Minecraft.getInstance().gameMode != null;
                Minecraft.getInstance().gameMode.handleContainerInput(client.player.inventoryMenu.containerId, finalnum, client.player.getInventory().getSelectedSlot(), ContainerInput.SWAP, client.player);
			}
		});
		keyBinding10 = KeyMappingHelper.registerKeyMapping(new KeyMapping(
				"key.iss.inv2x1",
				InputConstants.Type.KEYSYM,
				GLFW.GLFW_KEY_UNKNOWN,
				CATEGORY
		));

		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			while (keyBinding.consumeClick()) {
				if (client.player == null) return;
				int row = 2;
				int slot = 1;


				int finalnum = row * 9 + slot - 1;
                assert Minecraft.getInstance().gameMode != null;
                Minecraft.getInstance().gameMode.handleContainerInput(client.player.inventoryMenu.containerId, finalnum, client.player.getInventory().getSelectedSlot(), ContainerInput.SWAP, client.player);
			}
		});
		keyBinding11 = KeyMappingHelper.registerKeyMapping(new KeyMapping(
				"key.iss.inv2x2",
				InputConstants.Type.KEYSYM,
				GLFW.GLFW_KEY_UNKNOWN,
				CATEGORY
		));

		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			while (keyBinding.consumeClick()) {
				if (client.player == null) return;
				int row = 2;
				int slot = 2;


				int finalnum = row * 9 + slot - 1;
                assert Minecraft.getInstance().gameMode != null;
                Minecraft.getInstance().gameMode.handleContainerInput(client.player.inventoryMenu.containerId, finalnum, client.player.getInventory().getSelectedSlot(), ContainerInput.SWAP, client.player);
			}
		});
		keyBinding12 = KeyMappingHelper.registerKeyMapping(new KeyMapping(
				"key.iss.inv2x3",
				InputConstants.Type.KEYSYM,
				GLFW.GLFW_KEY_UNKNOWN,
				CATEGORY
		));

		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			while (keyBinding.consumeClick()) {
				if (client.player == null) return;
				int row = 2;
				int slot = 3;


				int finalnum = row * 9 + slot - 1;
                assert Minecraft.getInstance().gameMode != null;
                Minecraft.getInstance().gameMode.handleContainerInput(client.player.inventoryMenu.containerId, finalnum, client.player.getInventory().getSelectedSlot(), ContainerInput.SWAP, client.player);
			}
		});
		keyBinding13 = KeyMappingHelper.registerKeyMapping(new KeyMapping(
				"key.iss.inv2x4",
				InputConstants.Type.KEYSYM,
				GLFW.GLFW_KEY_UNKNOWN,
				CATEGORY
		));

		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			while (keyBinding.consumeClick()) {
				if (client.player == null) return;
				int row = 2;
				int slot = 4;


				int finalnum = row * 9 + slot - 1;
                assert Minecraft.getInstance().gameMode != null;
                Minecraft.getInstance().gameMode.handleContainerInput(client.player.inventoryMenu.containerId, finalnum, client.player.getInventory().getSelectedSlot(), ContainerInput.SWAP, client.player);
			}
		});
		keyBinding14 = KeyMappingHelper.registerKeyMapping(new KeyMapping(
				"key.iss.inv2x5",
				InputConstants.Type.KEYSYM,
				GLFW.GLFW_KEY_UNKNOWN,
				CATEGORY
		));

		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			while (keyBinding.consumeClick()) {
				if (client.player == null) return;
				int row = 2;
				int slot = 5;


				int finalnum = row * 9 + slot - 1;
                assert Minecraft.getInstance().gameMode != null;
                Minecraft.getInstance().gameMode.handleContainerInput(client.player.inventoryMenu.containerId, finalnum, client.player.getInventory().getSelectedSlot(), ContainerInput.SWAP, client.player);
			}
		});
		keyBinding15 = KeyMappingHelper.registerKeyMapping(new KeyMapping(
				"key.iss.inv2x6",
				InputConstants.Type.KEYSYM,
				GLFW.GLFW_KEY_UNKNOWN,
				CATEGORY
		));

		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			while (keyBinding.consumeClick()) {
				if (client.player == null) return;
				int row = 2;
				int slot = 6;


				int finalnum = row * 9 + slot - 1;
                assert Minecraft.getInstance().gameMode != null;
                Minecraft.getInstance().gameMode.handleContainerInput(client.player.inventoryMenu.containerId, finalnum, client.player.getInventory().getSelectedSlot(), ContainerInput.SWAP, client.player);
			}
		});
		keyBinding16 = KeyMappingHelper.registerKeyMapping(new KeyMapping(
				"key.iss.inv2x7",
				InputConstants.Type.KEYSYM,
				GLFW.GLFW_KEY_UNKNOWN,
				CATEGORY
		));

		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			while (keyBinding.consumeClick()) {
				if (client.player == null) return;
				int row = 2;
				int slot = 7;


				int finalnum = row * 9 + slot - 1;
                assert Minecraft.getInstance().gameMode != null;
                Minecraft.getInstance().gameMode.handleContainerInput(client.player.inventoryMenu.containerId, finalnum, client.player.getInventory().getSelectedSlot(), ContainerInput.SWAP, client.player);
			}
		});
		keyBinding17 = KeyMappingHelper.registerKeyMapping(new KeyMapping(
				"key.iss.inv2x8",
				InputConstants.Type.KEYSYM,
				GLFW.GLFW_KEY_UNKNOWN,
				CATEGORY
		));

		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			while (keyBinding.consumeClick()) {
				if (client.player == null) return;
				int row = 2;
				int slot = 8;


				int finalnum = row * 9 + slot - 1;
                assert Minecraft.getInstance().gameMode != null;
                Minecraft.getInstance().gameMode.handleContainerInput(client.player.inventoryMenu.containerId, finalnum, client.player.getInventory().getSelectedSlot(), ContainerInput.SWAP, client.player);
			}
		});
		keyBinding18 = KeyMappingHelper.registerKeyMapping(new KeyMapping(
				"key.iss.inv2x9",
				InputConstants.Type.KEYSYM,
				GLFW.GLFW_KEY_UNKNOWN,
				CATEGORY
		));

		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			while (keyBinding.consumeClick()) {
				if (client.player == null) return;
				int row = 2;
				int slot = 9;


				int finalnum = row * 9 + slot - 1;
                assert Minecraft.getInstance().gameMode != null;
                Minecraft.getInstance().gameMode.handleContainerInput(client.player.inventoryMenu.containerId, finalnum, client.player.getInventory().getSelectedSlot(), ContainerInput.SWAP, client.player);
			}
		});
		keyBinding19 = KeyMappingHelper.registerKeyMapping(new KeyMapping(
				"key.iss.inv3x1",
				InputConstants.Type.KEYSYM,
				GLFW.GLFW_KEY_UNKNOWN,
				CATEGORY
		));

		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			while (keyBinding.consumeClick()) {
				if (client.player == null) return;
				int row = 3;
				int slot = 1;


				int finalnum = row * 9 + slot - 1;
                assert Minecraft.getInstance().gameMode != null;
                Minecraft.getInstance().gameMode.handleContainerInput(client.player.inventoryMenu.containerId, finalnum, client.player.getInventory().getSelectedSlot(), ContainerInput.SWAP, client.player);
			}
		});
		keyBinding20 = KeyMappingHelper.registerKeyMapping(new KeyMapping(
				"key.iss.inv3x2",
				InputConstants.Type.KEYSYM,
				GLFW.GLFW_KEY_UNKNOWN,
				CATEGORY
		));

		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			while (keyBinding.consumeClick()) {
				if (client.player == null) return;
				int row = 3;
				int slot = 2;


				int finalnum = row * 9 + slot - 1;
                assert Minecraft.getInstance().gameMode != null;
                Minecraft.getInstance().gameMode.handleContainerInput(client.player.inventoryMenu.containerId, finalnum, client.player.getInventory().getSelectedSlot(), ContainerInput.SWAP, client.player);
			}
		});
		keyBinding21 = KeyMappingHelper.registerKeyMapping(new KeyMapping(
				"key.iss.inv3x3",
				InputConstants.Type.KEYSYM,
				GLFW.GLFW_KEY_UNKNOWN,
				CATEGORY
		));

		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			while (keyBinding.consumeClick()) {
				if (client.player == null) return;
				int row = 3;
				int slot = 3;


				int finalnum = row * 9 + slot - 1;
                assert Minecraft.getInstance().gameMode != null;
                Minecraft.getInstance().gameMode.handleContainerInput(client.player.inventoryMenu.containerId, finalnum, client.player.getInventory().getSelectedSlot(), ContainerInput.SWAP, client.player);
			}
		});
		keyBinding22 = KeyMappingHelper.registerKeyMapping(new KeyMapping(
				"key.iss.inv3x4",
				InputConstants.Type.KEYSYM,
				GLFW.GLFW_KEY_UNKNOWN,
				CATEGORY
		));

		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			while (keyBinding.consumeClick()) {
				if (client.player == null) return;
				int row = 3;
				int slot = 4;


				int finalnum = row * 9 + slot - 1;
                assert Minecraft.getInstance().gameMode != null;
                Minecraft.getInstance().gameMode.handleContainerInput(client.player.inventoryMenu.containerId, finalnum, client.player.getInventory().getSelectedSlot(), ContainerInput.SWAP, client.player);
			}
		});
		keyBinding23 = KeyMappingHelper.registerKeyMapping(new KeyMapping(
				"key.iss.inv3x5",
				InputConstants.Type.KEYSYM,
				GLFW.GLFW_KEY_UNKNOWN,
				CATEGORY
		));

		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			while (keyBinding.consumeClick()) {
				if (client.player == null) return;
				int row = 3;
				int slot = 5;


				int finalnum = row * 9 + slot - 1;
                assert Minecraft.getInstance().gameMode != null;
                Minecraft.getInstance().gameMode.handleContainerInput(client.player.inventoryMenu.containerId, finalnum, client.player.getInventory().getSelectedSlot(), ContainerInput.SWAP, client.player);
			}
		});
		keyBinding24 = KeyMappingHelper.registerKeyMapping(new KeyMapping(
				"key.iss.inv3x6",
				InputConstants.Type.KEYSYM,
				GLFW.GLFW_KEY_UNKNOWN,
				CATEGORY
		));

		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			while (keyBinding.consumeClick()) {
				if (client.player == null) return;
				int row = 3;
				int slot = 6;


				int finalnum = row * 9 + slot - 1;
                assert Minecraft.getInstance().gameMode != null;
                Minecraft.getInstance().gameMode.handleContainerInput(client.player.inventoryMenu.containerId, finalnum, client.player.getInventory().getSelectedSlot(), ContainerInput.SWAP, client.player);
			}
		});
		keyBinding25 = KeyMappingHelper.registerKeyMapping(new KeyMapping(
				"key.iss.inv3x7",
				InputConstants.Type.KEYSYM,
				GLFW.GLFW_KEY_UNKNOWN,
				CATEGORY
		));

		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			while (keyBinding.consumeClick()) {
				if (client.player == null) return;
				int row = 3;
				int slot = 7;


				int finalnum = row * 9 + slot - 1;
                assert Minecraft.getInstance().gameMode != null;
                Minecraft.getInstance().gameMode.handleContainerInput(client.player.inventoryMenu.containerId, finalnum, client.player.getInventory().getSelectedSlot(), ContainerInput.SWAP, client.player);
			}
		});
		keyBinding26 = KeyMappingHelper.registerKeyMapping(new KeyMapping(
				"key.iss.inv3x8",
				InputConstants.Type.KEYSYM,
				GLFW.GLFW_KEY_UNKNOWN,
				CATEGORY
		));

		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			while (keyBinding.consumeClick()) {
				if (client.player == null) return;
				int row = 3;
				int slot = 8;


				int finalnum = row * 9 + slot - 1;
                assert Minecraft.getInstance().gameMode != null;
                Minecraft.getInstance().gameMode.handleContainerInput(client.player.inventoryMenu.containerId, finalnum, client.player.getInventory().getSelectedSlot(), ContainerInput.SWAP, client.player);
			}
		});
		keyBinding27 = KeyMappingHelper.registerKeyMapping(new KeyMapping(
				"key.iss.inv3x9",
				InputConstants.Type.KEYSYM,
				GLFW.GLFW_KEY_UNKNOWN,
				CATEGORY
		));

		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			while (keyBinding.consumeClick()) {
				if (client.player == null) return;
				int row = 3;
				int slot = 9;


				int finalnum = row * 9 + slot - 1;
                assert Minecraft.getInstance().gameMode != null;
                Minecraft.getInstance().gameMode.handleContainerInput(client.player.inventoryMenu.containerId, finalnum, client.player.getInventory().getSelectedSlot(), ContainerInput.SWAP, client.player);
			}
		});
		keyBinding28 = KeyMappingHelper.registerKeyMapping(new KeyMapping(
				"key.iss.inv4x1",
				InputConstants.Type.KEYSYM,
				GLFW.GLFW_KEY_UNKNOWN,
				CATEGORY
		));

		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			while (keyBinding.consumeClick()) {
				if (client.player == null) return;
				int row = 4;
				int slot = 1;


				int finalnum = row * 9 + slot - 1;
                assert Minecraft.getInstance().gameMode != null;
                Minecraft.getInstance().gameMode.handleContainerInput(client.player.inventoryMenu.containerId, finalnum, client.player.getInventory().getSelectedSlot(), ContainerInput.SWAP, client.player);
			}
		});
		keyBinding29 = KeyMappingHelper.registerKeyMapping(new KeyMapping(
				"key.iss.inv4x2",
				InputConstants.Type.KEYSYM,
				GLFW.GLFW_KEY_UNKNOWN,
				CATEGORY
		));

		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			while (keyBinding.consumeClick()) {
				if (client.player == null) return;
				int row = 4;
				int slot = 2;


				int finalnum = row * 9 + slot - 1;
                assert Minecraft.getInstance().gameMode != null;
                Minecraft.getInstance().gameMode.handleContainerInput(client.player.inventoryMenu.containerId, finalnum, client.player.getInventory().getSelectedSlot(), ContainerInput.SWAP, client.player);
			}
		});
		keyBinding30 = KeyMappingHelper.registerKeyMapping(new KeyMapping(
				"key.iss.inv4x3",
				InputConstants.Type.KEYSYM,
				GLFW.GLFW_KEY_UNKNOWN,
				CATEGORY
		));

		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			while (keyBinding.consumeClick()) {
				if (client.player == null) return;
				int row = 4;
				int slot = 3;


				int finalnum = row * 9 + slot - 1;
                assert Minecraft.getInstance().gameMode != null;
                Minecraft.getInstance().gameMode.handleContainerInput(client.player.inventoryMenu.containerId, finalnum, client.player.getInventory().getSelectedSlot(), ContainerInput.SWAP, client.player);
			}
		});
		keyBinding31 = KeyMappingHelper.registerKeyMapping(new KeyMapping(
				"key.iss.inv4x4",
				InputConstants.Type.KEYSYM,
				GLFW.GLFW_KEY_UNKNOWN,
				CATEGORY
		));

		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			while (keyBinding.consumeClick()) {
				if (client.player == null) return;
				int row = 4;
				int slot = 4;


				int finalnum = row * 9 + slot - 1;
                assert Minecraft.getInstance().gameMode != null;
                Minecraft.getInstance().gameMode.handleContainerInput(client.player.inventoryMenu.containerId, finalnum, client.player.getInventory().getSelectedSlot(), ContainerInput.SWAP, client.player);
			}
		});
		keyBinding32 = KeyMappingHelper.registerKeyMapping(new KeyMapping(
				"key.iss.inv4x5",
				InputConstants.Type.KEYSYM,
				GLFW.GLFW_KEY_UNKNOWN,
				CATEGORY
		));

		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			while (keyBinding.consumeClick()) {
				if (client.player == null) return;
				int row = 4;
				int slot = 5;


				int finalnum = row * 9 + slot - 1;
                assert Minecraft.getInstance().gameMode != null;
                Minecraft.getInstance().gameMode.handleContainerInput(client.player.inventoryMenu.containerId, finalnum, client.player.getInventory().getSelectedSlot(), ContainerInput.SWAP, client.player);
			}
		});
		keyBinding33 = KeyMappingHelper.registerKeyMapping(new KeyMapping(
				"key.iss.inv4x6",
				InputConstants.Type.KEYSYM,
				GLFW.GLFW_KEY_UNKNOWN,
				CATEGORY
		));

		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			while (keyBinding.consumeClick()) {
				if (client.player == null) return;
				int row = 4;
				int slot = 6;


				int finalnum = row * 9 + slot - 1;
                assert Minecraft.getInstance().gameMode != null;
                Minecraft.getInstance().gameMode.handleContainerInput(client.player.inventoryMenu.containerId, finalnum, client.player.getInventory().getSelectedSlot(), ContainerInput.SWAP, client.player);
			}
		});
		keyBinding34 = KeyMappingHelper.registerKeyMapping(new KeyMapping(
				"key.iss.inv4x7",
				InputConstants.Type.KEYSYM,
				GLFW.GLFW_KEY_UNKNOWN,
				CATEGORY
		));

		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			while (keyBinding.consumeClick()) {
				if (client.player == null) return;
				int row = 4;
				int slot = 7;


				int finalnum = row * 9 + slot - 1;
                assert Minecraft.getInstance().gameMode != null;
                Minecraft.getInstance().gameMode.handleContainerInput(client.player.inventoryMenu.containerId, finalnum, client.player.getInventory().getSelectedSlot(), ContainerInput.SWAP, client.player);
			}
		});
		keyBinding35 = KeyMappingHelper.registerKeyMapping(new KeyMapping(
				"key.iss.inv4x8",
				InputConstants.Type.KEYSYM,
				GLFW.GLFW_KEY_UNKNOWN,
				CATEGORY
		));

		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			while (keyBinding.consumeClick()) {
				if (client.player == null) return;
				int row = 4;
				int slot = 8;


				int finalnum = row * 9 + slot - 1;
                assert Minecraft.getInstance().gameMode != null;
                Minecraft.getInstance().gameMode.handleContainerInput(client.player.inventoryMenu.containerId, finalnum, client.player.getInventory().getSelectedSlot(), ContainerInput.SWAP, client.player);
			}
		});
		keyBinding36 = KeyMappingHelper.registerKeyMapping(new KeyMapping(
				"key.iss.inv4x9",
				InputConstants.Type.KEYSYM,
				GLFW.GLFW_KEY_UNKNOWN,
				CATEGORY
		));

		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			while (keyBinding.consumeClick()) {
				if (client.player == null) return;
				int row = 4;
				int slot = 9;


				int finalnum = row * 9 + slot - 1;
                assert Minecraft.getInstance().gameMode != null;
                Minecraft.getInstance().gameMode.handleContainerInput(client.player.inventoryMenu.containerId, finalnum, client.player.getInventory().getSelectedSlot(), ContainerInput.SWAP, client.player);
			}
		});




















	}
}