package com.google.appinventor.components.runtime;

import android.util.Log;
import com.appybuilder.iab.v3.BillingProcessor;
import com.appybuilder.iab.v3.Constants;
import com.appybuilder.iab.v3.PurchaseInfo;
import com.appybuilder.iab.v3.SkuDetails;
import com.appybuilder.iab.v3.TransactionDetails;
import com.google.appinventor.components.annotations.DesignerComponent;
import com.google.appinventor.components.annotations.DesignerProperty;
import com.google.appinventor.components.annotations.PropertyCategory;
import com.google.appinventor.components.annotations.SimpleEvent;
import com.google.appinventor.components.annotations.SimpleFunction;
import com.google.appinventor.components.annotations.SimpleObject;
import com.google.appinventor.components.annotations.SimpleProperty;
import com.google.appinventor.components.annotations.UsesLibraries;
import com.google.appinventor.components.annotations.UsesPermissions;
import com.google.appinventor.components.common.ComponentCategory;
import com.google.appinventor.components.common.PropertyTypeConstants;
import com.google.appinventor.components.runtime.util.YailList;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@SimpleObject
@UsesPermissions(permissionNames = "com.android.vending.BILLING")
@DesignerComponent(category = ComponentCategory.MONETIZE, description = "<p>InAppBilling component lets you sell digital content from inside your applications. It can be used to sell a wide range of content, including downloadable content such as media files or photos, virtual content such as game levels or potions, premium services and features, and more. You can use In-app Billing to sell products as: <ul> <li>Standard in-app products (one-time billing), or</li> <li>Subscriptions (recurring, automated billing)</li></ul><p> For more information, please see here: http://tinyurl.com/m3acuk3 and here: http://tinyurl.com/cl7nyuv", iconName = "images/billing.png", nonVisible = true, version = 1)
@UsesLibraries(libraries = "appybuilder-billing3-1.0.32.jar")
public class InAppBilling extends AndroidNonvisibleComponent implements Component, BillingProcessor.IBillingHandler {
    private String LOG_TAG;
    BillingProcessor billingProcessor;
    private final ComponentContainer container;
    private String licenseKey;

    public InAppBilling(ComponentContainer container) {
        super(container.$form());
        this.licenseKey = "LICENSE_KEY";
        this.LOG_TAG = "InAppBilling";
        this.container = container;
        initBillingProcessor();
    }

    private void initBillingProcessor() {
        this.billingProcessor = new BillingProcessor(this.container.$context(), this.licenseKey, this);
        this.container.$form().billingProcessor = this.billingProcessor;
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR)
    @DesignerProperty(defaultValue = "LICENSE_KEY", editorType = PropertyTypeConstants.PROPERTY_TYPE_TEXTAREA)
    public void LicenseKey(String licenseKey) {
        this.licenseKey = licenseKey;
        initBillingProcessor();
    }

    @SimpleProperty(category = PropertyCategory.BEHAVIOR)
    public String LicenseKey() {
        return this.licenseKey;
    }

    @SimpleFunction(description = "Starts the purchase for the Product ID from Google Play Console")
    public void StartPurchase(String productId) {
        if (this.billingProcessor == null) {
            LicenseKey(this.licenseKey);
        }
        this.billingProcessor.purchase(this.container.$form(), productId);
    }

    @SimpleFunction(description = "Use to determine if product has been purchased this product")
    public boolean IsPurchased(String productId) {
        if (this.billingProcessor != null) {
            return this.billingProcessor.isPurchased(productId);
        }
        LicenseKey(this.licenseKey);
        return false;
    }

    @SimpleFunction(description = "Use to determine if user has subscribed to this product")
    public boolean IsSubscribed(String productId) {
        if (this.billingProcessor != null) {
            return this.billingProcessor.isSubscribed(productId);
        }
        LicenseKey(this.licenseKey);
        return false;
    }

    @SimpleFunction(description = "Retrieves list of owned products")
    public YailList ListOwnedProducts() {
        if (this.billingProcessor == null) {
            LicenseKey(this.licenseKey);
            return YailList.makeEmptyList();
        }
        List<String> items = this.billingProcessor.listOwnedProducts();
        if (items == null) {
            return YailList.makeEmptyList();
        }
        return YailList.makeList((List) items);
    }

    @SimpleFunction(description = "Retrieves list of owned subscriptions")
    public YailList ListOwnedSubscriptions() {
        if (this.billingProcessor == null) {
            LicenseKey(this.licenseKey);
            return YailList.makeEmptyList();
        }
        List<String> items = this.billingProcessor.listOwnedSubscriptions();
        if (items == null) {
            return YailList.makeEmptyList();
        }
        return YailList.makeList((List) items);
    }

    @SimpleFunction(description = "Starts the subscription for the Subscription (Product) ID from Google Play Console")
    public void StartSubscription(String productId) {
        if (this.billingProcessor == null) {
            LicenseKey(this.licenseKey);
        }
        this.billingProcessor.subscribe(this.container.$form(), productId);
    }

    @SimpleFunction(description = "Get Product details for the Product ID")
    public YailList GetPurchaseListingDetails(String productId) {
        if (this.billingProcessor == null) {
            initBillingProcessor();
        }
        return buildSkuDetail(this.billingProcessor.getPurchaseListingDetails(productId));
    }

    @SimpleFunction(description = "Get subscription detail for the Subscription (product) ID")
    public YailList GetSubscriptioListingDetails(String productId) {
        if (this.billingProcessor == null) {
            initBillingProcessor();
        }
        return buildSkuDetail(this.billingProcessor.getSubscriptionListingDetails(productId));
    }

    @SimpleFunction(description = "Get transaction detail for the product ID. Will return empty list if transaction for purchase doesn't exist")
    public YailList GetPurchaseTransactionDetails(String productId) {
        if (this.billingProcessor == null) {
            initBillingProcessor();
        }
        TransactionDetails transactionDetails = this.billingProcessor.getPurchaseTransactionDetails(productId);
        return buildTransactionDetail(transactionDetails);
    }

    @SimpleFunction(description = "Get transaction detail for the Subscription (product) ID. Will return empty list if transaction for subscription doesn't exist")
    public YailList GetSubscriptionTransactionDetails(String productId) {
        if (this.billingProcessor == null) {
            initBillingProcessor();
        }
        TransactionDetails transactionDetails = this.billingProcessor.getSubscriptionTransactionDetails(productId);
        return buildTransactionDetail(transactionDetails);
    }

    @SimpleFunction(description = "Consume the last purchase of the given product to allow re-purchase of this item.")
    public boolean ConsumePurchase(String productId) {
        if (this.billingProcessor == null) {
            initBillingProcessor();
        }
        return this.billingProcessor.consumePurchase(productId);
    }

    @SimpleFunction(description = "Since Google's doesn't provide any callbacks to handle canceled and/or expired subscriptions you have to handle it on your own by running this block periodically. Executing this will restore purchases & subscriptions.")
    public boolean LoadOwnedPurchasesFromGoogle() {
        if (this.billingProcessor == null) {
            initBillingProcessor();
        }
        return this.billingProcessor.loadOwnedPurchasesFromGoogle();
    }

    private YailList buildSkuDetail(SkuDetails skuDetails) {
        if (this.billingProcessor == null || skuDetails == null) {
            return YailList.makeEmptyList();
        }
        ArrayList<String> myList = new ArrayList<>();
        myList.add("productId=" + skuDetails.productId);
        myList.add("title=" + skuDetails.title);
        myList.add("description=" + skuDetails.description);
        myList.add("isSubscription=" + skuDetails.isSubscription);
        myList.add("priceText=" + skuDetails.priceText);
        myList.add("currency=" + skuDetails.currency);
        return YailList.makeList((List) myList);
    }

    private YailList buildTransactionDetail(TransactionDetails tranDetails) {
        PurchaseInfo.ResponseData responseData;
        if (this.billingProcessor == null || tranDetails == null) {
            return YailList.makeEmptyList();
        }
        ArrayList<String> myList = new ArrayList<>();
        myList.add("productId=" + tranDetails.productId);
        myList.add("orderId=" + tranDetails.orderId);
        myList.add("purchaseDateTime=" + formatDate(tranDetails.purchaseTime));
        PurchaseInfo purchaseInfo = tranDetails.purchaseInfo;
        if (purchaseInfo != null && (responseData = purchaseInfo.parseResponseData()) != null) {
            myList.add("purchaseStateName=" + responseData.purchaseState.name());
            myList.add("purchaseState=" + responseData.purchaseState);
        }
        return YailList.makeList((List) myList);
    }

    @Override // com.appybuilder.iab.v3.BillingProcessor.IBillingHandler
    public void onBillingInitialized() {
        Log.i(this.LOG_TAG, "onBillingInitialized");
        List<String> ownedProducts = this.billingProcessor.listOwnedProducts();
        List<String> ownedSubscriptions = this.billingProcessor.listOwnedSubscriptions();
        BillingInitialized(true, YailList.makeList((List) ownedProducts), YailList.makeList((List) ownedSubscriptions));
    }

    @SimpleEvent(description = "Triggered when Google Play In-App Billing is initialized")
    public boolean BillingInitialized(boolean isReadyToPurchase, YailList ownedProducts, YailList ownedSubscriptions) {
        return EventDispatcher.dispatchEvent(this, "BillingInitialized", Boolean.valueOf(isReadyToPurchase), ownedProducts, ownedSubscriptions);
    }

    @SimpleEvent(description = "Triggered when a product was purchased")
    public boolean ProductPurchased(String prodId, String orderId, boolean isAutoRenewing, String purchaseDateTime) {
        return EventDispatcher.dispatchEvent(this, "ProductPurchased", prodId, orderId, Boolean.valueOf(isAutoRenewing), purchaseDateTime);
    }

    @SimpleEvent(description = "Triggered when a billing error occurs")
    public boolean BillingError(int errorCode, String message) {
        return EventDispatcher.dispatchEvent(this, "BillingError", Integer.valueOf(errorCode), message);
    }

    @SimpleEvent(description = "Triggered when purchase history was restored and the list of all owned Product or Subscription ID's was loaded from Google Play")
    public void PurchaseHistoryRestored(YailList purchaseHistory) {
        EventDispatcher.dispatchEvent(this, "PurchaseHistoryRestored", purchaseHistory);
    }

    @Override // com.appybuilder.iab.v3.BillingProcessor.IBillingHandler
    public void onProductPurchased(String productId, TransactionDetails details) {
        Log.i(this.LOG_TAG, "onProductPurchased transaction details are: " + details);
        String prodId = details.productId;
        String orderId = details.orderId;
        PurchaseInfo purchaseInfo = details.purchaseInfo;
        PurchaseInfo.ResponseData responseData = purchaseInfo.parseResponseData();
        boolean isAutoRenewing = responseData.autoRenewing;
        Date purchaseTime = details.purchaseTime;
        ProductPurchased(prodId, orderId, isAutoRenewing, formatDate(purchaseTime));
    }

    @Override // com.appybuilder.iab.v3.BillingProcessor.IBillingHandler
    public void onPurchaseHistoryRestored() {
        Log.i(this.LOG_TAG, "onPurchaseHistoryRestored");
        if (this.billingProcessor != null) {
            List<String> ownedSkus = new ArrayList<>();
            for (String sku : this.billingProcessor.listOwnedProducts()) {
                ownedSkus.add(sku);
            }
            for (String sku2 : this.billingProcessor.listOwnedSubscriptions()) {
                ownedSkus.add(sku2);
            }
            PurchaseHistoryRestored(YailList.makeList((List) ownedSkus));
        }
    }

    private String formatDate(Date date) {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
        return dateFormat.format(date);
    }

    @Override // com.appybuilder.iab.v3.BillingProcessor.IBillingHandler
    public void onBillingError(int errorCode, Throwable error) {
        Log.i(this.LOG_TAG, "onBillingError");
        BillingError(errorCode, Constants.BILLING_ERROR.get(Integer.valueOf(errorCode)));
    }
}
