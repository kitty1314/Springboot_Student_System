#!/bin/bash
DB_NAME="student_db"
BACKUP_DIR="./backups"
DATE=$(date +%Y%m%d_%H%M%S)
BACKUP_FILE="$BACKUP_DIR/${DB_NAME}_$DATE.sql"

mkdir -p "$BACKUP_DIR"

echo "Starting backup of database $DB_NAME ..."
/usr/local/mysql/bin/mysqldump student_db > "$BACKUP_FILE"

if [ $? -eq 0 ] && [ -s "$BACKUP_FILE" ]; then
    echo "✅ Backup successful: $BACKUP_FILE"
    gzip "$BACKUP_FILE"
    echo "   Compressed to: ${BACKUP_FILE}.gz"
else
    echo "❌ Backup failed or backup file is empty"
    exit 1
fi

find "$BACKUP_DIR" -name "*.sql.gz" -mtime +7 -delete
echo "Old backups cleaned up"