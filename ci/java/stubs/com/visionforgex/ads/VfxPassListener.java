package com.visionforgex.ads; public interface VfxPassListener { void onPurchaseRequested(String productId, int hours); void onPassChanged(boolean active, long untilMs); }
