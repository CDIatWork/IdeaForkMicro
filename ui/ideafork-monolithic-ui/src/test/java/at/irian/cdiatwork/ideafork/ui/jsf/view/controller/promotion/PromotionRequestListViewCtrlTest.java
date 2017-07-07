package at.irian.cdiatwork.ideafork.ui.jsf.view.controller.promotion;

import org.junit.Test;

public class PromotionRequestListViewCtrlTest {
    @Test(expected = IllegalStateException.class)
    public void searchHintWithDeferredElExpression() {
        applyFilter("#{1 + 1}");
    }

    @Test(expected = IllegalStateException.class)
    public void searchHintWithImmediateElExpression() {
        applyFilter("${1 + 1}");
    }

    private static void applyFilter(String searchHint) {
        PromotionRequestListViewCtrl promotionRequestListViewCtrl = new PromotionRequestListViewCtrl();
        promotionRequestListViewCtrl.setSearchHint(searchHint);
        promotionRequestListViewCtrl.applyFilter();
    }
}
