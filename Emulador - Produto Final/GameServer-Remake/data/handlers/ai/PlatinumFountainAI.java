package ai;

import com.aionemu.commons.utils.Rnd;
import com.aionemu.gameserver.ai.AIName;
import com.aionemu.gameserver.model.gameobjects.Npc;
import com.aionemu.gameserver.model.gameobjects.player.Player;
import com.aionemu.gameserver.services.item.ItemService;
import com.aionemu.gameserver.utils.PacketSendUtility;

/**
 * @author Lost Academy Group
 */
@AIName("fountain")
public class PlatinumFountainAI extends ActionItemNpcAI {

	public PlatinumFountainAI(Npc owner) {
		super(owner);
	}

	@Override
	protected void handleDialogStart(Player player) {
		if (player.getInventory().getItemCountByItemId(186000030) > 0) {
			super.handleDialogStart(player);
			PacketSendUtility.sendMessage(player, "Teste sua sorte e jogue uma Medalha de Ouro na Fonte!");
		} else
			PacketSendUtility.sendMessage(player, "Você não tem Medalhas de Ouro para jogar na Fonte.");
	}

	@Override
	protected void handleUseItemFinish(Player player) {
		if (!player.getInventory().decreaseByItemId(186000030, 1))
			return;

		if (Rnd.chance() < 10) {
			ItemService.addItem(player, 186000096, 1);
			PacketSendUtility.sendMessage(player, "Sortudo! Uma Medalha de Platina pura acabou de saltar da Fonte!");
		} else {
			ItemService.addItem(player, 182005205, 1);
			PacketSendUtility.sendMessage(player, "Hmmm, você deu azar, recebeu só uma porcaria enferrujada!");
		}
	}
}
