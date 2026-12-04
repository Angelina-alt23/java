module order.processing {
    requires order.model;
    requires order.storage;
    requires order.sync;
    requires javafaker;
    exports com.example.orders.processing;
}
