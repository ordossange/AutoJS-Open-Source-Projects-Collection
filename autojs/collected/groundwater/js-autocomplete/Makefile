help:
	@echo "Hello"

VAR=var
DATA=$(VAR)/data
TXT=$(VAR)/txt
MODEL=$(VAR)/models
DB=$(VAR)/db
STAMP=$(VAR)/stamps
TMP=$(VAR)/tmp
LOG=$(VAR)/log
POSTGRES=$(STAMP)/db.setup
GITHUB=$(DATA)/github

DIRS=$(VAR) $(DATA) $(MODEL) $(DB) $(STAMP) $(TMP) $(LOG) $(GITHUB)
clean-db:
	pg_ctl stop -D $(DB) || true
	rm -ff $(STAMP)/db.*
	rm -rf $(DB)
train: $(STAMP)/train
postgres: $(POSTGRES)
tfjs: $(MODEL)/latest.jsmodel/model.js
server: $(STAMP)/server.pid
server-stop:
	kill -9 $(shell cat $(STAMP)/server.pid) || true
	rm -f $(STAMP)/server.pid
train-nosave: $(DATA)/latest.tfrec $(VAR) $(DATA)/latest.count
	$(eval DATASIZE := $(shell cat $(DATA)/latest.count))
	train \
		--train $(DATA)/latest.tfrec \
		--epochs $(EPOCHS) \
		--epoch-size $(DATASIZE) \
		--no-checkpoint\
		--batch-size $(BATCH_SIZE)
export:
	mkdir -p $(VAR)/export
	cd lib/server && npm install
	rsync -arv --exclude node_modules lib/server/ $(VAR)/export/server/ --delete
	cp -r $(MODEL)/latest.jsmodel $(VAR)/export/model
	cp -r $(DATA)/latest-encoding.json $(VAR)/export/encoding.json
	@echo "----> npm run deploy"
tfrec: $(DATA)/latest.tfrec

# -- Database -- #

$(STAMP)/db.initdb: $(STAMP)/dirs
	initdb -D $(DB)
	touch $@

$(STAMP)/db.postgres: $(STAMP)/db.initdb
	pg_ctl -D $(DB) -l /dev/null start
	touch $@

$(STAMP)/dirs:
	mkdir -p $(DIRS)
	touch $@

$(STAMP)/db.createdb: $(STAMP)/db.postgres
	createdb $(USER)
	touch $@

$(STAMP)/db.setup: $(STAMP)/db.createdb
	psql $(USER) < ./setupdb.sql
	touch $@

NOW=$(shell date +'%y.%m.%d-%H.%M.%S')
BATCH_SIZE?=128
EPOCHS?=1

# -- train -- #
$(STAMP)/train: $(DATA)/latest.tfrec $(VAR) $(DATA)/latest.count
	$(eval DATASIZE := $(shell cat $(DATA)/latest.count))
	train \
		--restore $(MODEL)/latest.hdf5 \
		--save $(MODEL)/$(NOW).hdf5 \
		--train $(DATA)/latest.tfrec \
		--epochs $(EPOCHS) \
		--epoch-size $(DATASIZE) \
		--no-checkpoint\
		--batch-size $(BATCH_SIZE)
	rm -f $(MODEL)/latest.hdf5
	ln -s $(NOW).hdf5 $(MODEL)/latest.hdf5
	touch $@

BATCH_SIZE=128
SLICES_SIZE=128
MODEL_VERSION=conv_v1

model.json: $(MODEL)/latest.jsmodel/model.json
$(MODEL)/latest.jsmodel/model.json: $(MODEL)/latest.hdf5
	train --restore $(MODEL)/latest.hdf5 --batch-size $(BATCH_SIZE) --model $(MODEL_VERSION) --slices-size $(SLICES_SIZE) --export $(MODEL)/latest-full-model.hdf5
	tensorflowjs_converter --input_format keras $(MODEL)/latest-full-model.hdf5 $(MODEL)/latest.jsmodel

$(DATA)/latest.tfrec: $(DATA)/latest.jsons $(DATA)/latest.count
	json2tfrec --limit $(shell cat $(DATA)/latest.count) $(DATA)/latest.jsons $@

$(DATA)/latest.count: $(DATA)/latest.jsons
	cat $(DATA)/latest.jsons | wc -l | awk '{$$1=$$1};1' > $@

$(DATA)/latest.jsons: $(STAMP)/db.files
	count $(shell cat $(DATA)/latest.count) > $(DATA)/latest.jsons

$(STAMP)/db.files: $(STAMP)/db.count $(POSTGRES) $(DATA)/latest-encoding.json
	cat $(SOURCES) | tokenize --encode tokenize $(DATA)/latest-encoding.json

# SOURCES=$(TXT)/sources.txt
# DB_COUNT=$(STAMP)/db.count

# $(DB_COUNT): $(SOURCES) $(POSTGRES)
# 	cat $(SOURCES) | load
# 	touch $@

# $(SOURCES):
# 	find $(DATA)/github -name \*.js -type f | grep -v node_modules | pv -lc > $@

# Encoder
encode: $(STAMP)/encoder.load-db

TEST:
	@echo $(NEEDS_ENCODING)

$(STAMP)/encoder.load-db: $(POSTGRES) $(STAMP)/find.tarballs
	find $(GITHUB) -name master.tar.gz -type f -exec dirname "{}" \; | xargs tokenize.db
	touch $@

# GitHub Sources

$(TXT)/tarballs.txt:
	find $(GITHUB) -name master.tar.gz -type f | sed -e 's#$(GITHUB)/##' -e 's#/master.tar.gz##' > $@

find-following: $(patsubst %,$(GITHUB)/%/.following,$(shell cat $(TXT)/github.txt))
$(GITHUB)/%/.following:
	gh.user -C $(GITHUB) $(shell basename $(shell dirname $@)) \
	| xargs -n 100 fs.mkdir -C $(GITHUB) && \
	touch $@

FIFO=var/tmp/server.pipe

find-repos: $(patsubst %,$(GITHUB)/%/.repos,$(shell cat $(TXT)/names.txt))
$(GITHUB)/%/.repos:
	gh.repos -C $(GITHUB) $(shell basename $(shell dirname $@)) && \
	touch $@

find-packages: $(patsubst %,$(GITHUB)/%/.packagejson,$(shell cat $(TXT)/repos.txt))
$(GITHUB)/%/.packagejson:
	gh.file -C $(GITHUB) $(subst /.packagejson,,$(subst $(GITHUB)/,,$@)) && \
	touch $@

find-tarballs: $(patsubst %,$(GITHUB)/%/master.tar.gz,$(shell cat $(TXT)/tarballs.txt))
$(GITHUB)/%/master.tar.gz:
	gh.tar -C $(GITHUB) $(subst /master.tar.gz,,$(subst $(GITHUB)/,,$@))

tokenize: $(patsubst %,$(GITHUB)/%/.tokenized,$(shell cat $(TXT)/tokenize.txt))
%/.tokenized: %/master.tar.gz $(POSTGRES)
	@echo tokenize $@ > $(FIFO)
 
clean-tokenize:
	cat $(TXT)/tokenize.txt | sed -e 's#^#$(GITHUB)\/#' -e 's#$$#/.tokenized#' | xargs rm -f
