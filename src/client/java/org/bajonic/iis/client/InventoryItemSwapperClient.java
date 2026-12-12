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


		keyBinding = KeyMappingHelper.registerKeyMapping(new KeyMapping(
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
		keyBinding = KeyMappingHelper.registerKeyMapping(new KeyMapping(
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
		keyBinding = KeyMappingHelper.registerKeyMapping(new KeyMapping(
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
		keyBinding = KeyMappingHelper.registerKeyMapping(new KeyMapping(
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
		keyBinding = KeyMappingHelper.registerKeyMapping(new KeyMapping(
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
		keyBinding = KeyMappingHelper.registerKeyMapping(new KeyMapping(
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
		keyBinding = KeyMappingHelper.registerKeyMapping(new KeyMapping(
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
		keyBinding = KeyMappingHelper.registerKeyMapping(new KeyMapping(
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
		keyBinding = KeyMappingHelper.registerKeyMapping(new KeyMapping(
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
		keyBinding = KeyMappingHelper.registerKeyMapping(new KeyMapping(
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
		keyBinding = KeyMappingHelper.registerKeyMapping(new KeyMapping(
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
		keyBinding = KeyMappingHelper.registerKeyMapping(new KeyMapping(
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
		keyBinding = KeyMappingHelper.registerKeyMapping(new KeyMapping(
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
		keyBinding = KeyMappingHelper.registerKeyMapping(new KeyMapping(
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
		keyBinding = KeyMappingHelper.registerKeyMapping(new KeyMapping(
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
		keyBinding = KeyMappingHelper.registerKeyMapping(new KeyMapping(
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
		keyBinding = KeyMappingHelper.registerKeyMapping(new KeyMapping(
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
		keyBinding = KeyMappingHelper.registerKeyMapping(new KeyMapping(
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
		keyBinding = KeyMappingHelper.registerKeyMapping(new KeyMapping(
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
		keyBinding = KeyMappingHelper.registerKeyMapping(new KeyMapping(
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
		keyBinding = KeyMappingHelper.registerKeyMapping(new KeyMapping(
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
		keyBinding = KeyMappingHelper.registerKeyMapping(new KeyMapping(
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
		keyBinding = KeyMappingHelper.registerKeyMapping(new KeyMapping(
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
		keyBinding = KeyMappingHelper.registerKeyMapping(new KeyMapping(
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
		keyBinding = KeyMappingHelper.registerKeyMapping(new KeyMapping(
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
		keyBinding = KeyMappingHelper.registerKeyMapping(new KeyMapping(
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
		keyBinding = KeyMappingHelper.registerKeyMapping(new KeyMapping(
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
		keyBinding = KeyMappingHelper.registerKeyMapping(new KeyMapping(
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
		keyBinding = KeyMappingHelper.registerKeyMapping(new KeyMapping(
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
		keyBinding = KeyMappingHelper.registerKeyMapping(new KeyMapping(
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
		keyBinding = KeyMappingHelper.registerKeyMapping(new KeyMapping(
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
		keyBinding = KeyMappingHelper.registerKeyMapping(new KeyMapping(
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
		keyBinding = KeyMappingHelper.registerKeyMapping(new KeyMapping(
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
		keyBinding = KeyMappingHelper.registerKeyMapping(new KeyMapping(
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
		keyBinding = KeyMappingHelper.registerKeyMapping(new KeyMapping(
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