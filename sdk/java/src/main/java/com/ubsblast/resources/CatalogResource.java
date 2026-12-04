package com.ubsblast.resources;

import static com.ubsblast.http.Http.encodeSegment;

import com.ubsblast.UbsBlastClient;
import com.ubsblast.http.HttpMethod;
import com.ubsblast.model.CatalogInfo;
import com.ubsblast.model.CatalogProduct;
import com.ubsblast.model.CatalogProductsQuery;
import com.ubsblast.model.PaginatedProducts;
import com.ubsblast.model.ProductMessageResponse;
import com.ubsblast.model.SendProductRequest;

/**
 * Catalog resource — WhatsApp Business catalog, products, and product sends.
 *
 * <p>The catalog controller is mounted under the session root, so catalog reads are
 * {@code /catalog...} while product sends share the messages namespace
 * ({@code /messages/send-product}). Write operations
 * require an OPERATOR-level key.
 */
public final class CatalogResource {
    private final UbsBlastClient client;

    public CatalogResource(UbsBlastClient client) {
        this.client = client;
    }

    /**
     * Get the business catalog info, or {@code null} when the account has no catalog. Baileys only;
     * whatsapp-web.js answers {@code 501}.
     */
    public CatalogInfo info(String sessionId) {
        return client.request(
            HttpMethod.GET, "/api/sessions/" + encodeSegment(sessionId) + "/catalog", null, null, CatalogInfo.class);
    }

    /**
     * List catalog products. Returns a {@code { products, pagination }} page. Baileys only;
     * whatsapp-web.js answers {@code 501}.
     */
    public PaginatedProducts products(String sessionId, CatalogProductsQuery query) {
        return client.request(
            HttpMethod.GET,
            "/api/sessions/" + encodeSegment(sessionId) + "/catalog/products",
            query,
            null,
            PaginatedProducts.class);
    }

    /**
     * Get a single product by id, or {@code null} when no product in the catalog carries that id.
     * Baileys only; whatsapp-web.js answers {@code 501}.
     */
    public CatalogProduct product(String sessionId, String productId) {
        return client.request(
            HttpMethod.GET,
            "/api/sessions/" + encodeSegment(sessionId) + "/catalog/products/" + encodeSegment(productId),
            null,
            null,
            CatalogProduct.class);
    }

    /**
     * Send a product message. Requires an OPERATOR-level key. Shares the messages path. Baileys only;
     * whatsapp-web.js answers {@code 501}.
     */
    public ProductMessageResponse sendProduct(String sessionId, SendProductRequest body) {
        return client.request(
            HttpMethod.POST,
            "/api/sessions/" + encodeSegment(sessionId) + "/messages/send-product",
            null,
            body,
            ProductMessageResponse.class);
    }
}
