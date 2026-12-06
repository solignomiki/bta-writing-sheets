package solignomiki.writingsheets.item;

import net.minecraft.core.item.Item;
import net.minecraft.core.item.Items;
import net.minecraft.core.util.collection.NamespaceID;
import org.jetbrains.annotations.Nullable;
import solignomiki.writingsheets.Utilities;
import solignomiki.writingsheets.WritingSheets;
import turniplabs.halplibe.helper.ItemBuilder;
import turniplabs.halplibe.helper.creativeInventory.CreativeInventoryPlacement;


public class ModItems {
	private static Integer stackSize = null;
	@Nullable
	private static String overrideKey = null;

	public static Item writingSheetItem = new ItemBuilder(WritingSheets.MOD_ID)
		.setStackSize(1)
		.setKey("writingsheets.writingsheet")
		.setCreativeInventoryPlacement(new CreativeInventoryPlacement.After(() -> Items.PAPER))
		.build(new ItemWritingSheet("writingsheet", NamespaceID.fromPool(WritingSheets.MOD_ID, "writingsheet"), Utilities.nextID()));

	public static void init() {

	}

}
