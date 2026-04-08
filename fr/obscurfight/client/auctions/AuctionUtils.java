package fr.obscurfight.client.auctions;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;

import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.TimeUnit;

public class AuctionUtils {
	
	public static int MAX_ITEM_PER_PAGE = 14;
	public static long UPDATE_INTERVAL = TimeUnit.SECONDS.toMillis(9L);
	
	public static List<AuctionItem> searchAuctionItems(final String text) {
        List<AuctionItem> result = Lists.newArrayList();
        List<AuctionItem> items = AuctionManager.getInstance().getItems();
        if (text == null || text.isEmpty()) {
            return Lists.newArrayList(items);
        }
        final String convertedText = text.toLowerCase();
        Map<AuctionItem, String> namedMap = Maps.newConcurrentMap();
        for (AuctionItem item : items) {
            namedMap.put(item, item.getItem().getDisplayName().toLowerCase());
        }
        for (Entry<AuctionItem, String> candidate : namedMap.entrySet()) {
            String display = candidate.getValue();
            if (display.startsWith(convertedText))
                continue;
            if (display.contains(convertedText))
                continue;
            namedMap.remove(candidate.getKey());
        }
        result.addAll(namedMap.keySet());     
        return result;
    }
}
