INSERT INTO users (name, email) VALUES
('田中 太郎', 'taro@example.com'),
('佐藤 花子', 'hanako@example.com'),
('鈴木 次郎', 'jiro@example.com');

INSERT INTO projects (name, client_name, description) VALUES
('A社 ECサイトリプレイス', 'A社', '既存ECのリプレイス案件'),
('B社 基幹システム刷新', 'B社', '基幹システムの再構築');

INSERT INTO tasks (project_id, assignee_id, title, description, due_date, estimate_hours, status) VALUES
(1, 1, '要件ヒアリング', 'クライアントとの要件整理MTG', '2025-11-20', 4.0, 'TODO'),
(1, 2, 'UIプロト作成', 'トップページのワイヤーフレーム', '2025-11-25', 8.0, 'IN_PROGRESS'),
(1, 3, 'DB設計', '商品・注文テーブルのER設計', '2025-11-30', 10.0, 'REVIEW'),
(1, 1, 'API実装', '商品検索APIの実装', '2025-12-05', 16.0, 'DONE'),
(2, 2, '現行調査', '現行システムの業務フロー調査', '2025-11-22', 6.0, 'IN_PROGRESS');

INSERT INTO risks (project_id, title, description, severity, probability, mitigation, status) VALUES
(1, '要件の頻繁な変更', 'クライアント側で要件が固まっていない可能性', 'HIGH', 'MEDIUM', 'イテレーション単位で要件凍結ポイントを設定', 'OPEN'),
(1, '性能問題', 'ピーク時アクセスに耐えられないリスク', 'MEDIUM', 'LOW', '早期に負荷テストを実施しボトルネックを特定', 'OPEN'),
(2, '担当者の離任', 'キーパーソンの退職リスク', 'HIGH', 'LOW', 'ナレッジ共有と引き継ぎ資料の整備', 'MITIGATED');
