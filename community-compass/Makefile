
.PHONY: start dev stop restart

start:
	chmod +x scripts/start-dev.sh scripts/stop-dev.sh
	./scripts/start-dev.sh

dev:
	$(MAKE) start

stop:
	./scripts/stop-dev.sh

restart:
	$(MAKE) stop
	$(MAKE) start