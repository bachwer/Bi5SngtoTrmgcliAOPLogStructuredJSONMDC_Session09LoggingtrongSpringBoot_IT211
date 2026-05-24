# Vì sao JSON Log vượt trội hơn Text Log trên ELK/Datadog

- Dễ parse và phân tích dữ liệu:
    - JSON log có cấu trúc key-value rõ ràng.
    - ELK/Datadog có thể tự động tách các field như:
        - timestamp
        - level
        - requestId
        - serviceName
        - errorCode
    - Hỗ trợ filter, search và thống kê cực nhanh.

- Hỗ trợ monitor & dashboard realtime:
    - Có thể vẽ biểu đồ số lượng ERROR/WARN theo thời gian.
    - Dễ truy vết request lỗi theo requestId xuyên suốt nhiều microservices.
    - Giảm thời gian debug production.