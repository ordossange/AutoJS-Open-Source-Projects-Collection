ROOT=../../var/data/github

tsc: out/.tsc

out/.tsc: *.ts
	npx tsc
	touch $@

find-following: out/.tsc
	find $(ROOT) -mindepth 1 -maxdepth 2 -type d '!' \
		-exec test -e "{}/.following" ';' \
		-exec basename {} \; \
	| while read f;\
		do \
			make $(ROOT)/$$f/.following;\
		done

$(ROOT)/%/.following:
	node out/gh.user.js -C $(ROOT) $(shell basename $(shell dirname $@)) \
	| xargs -n 100 node out/fs.mkdir.js -C $(ROOT)
	touch $@

find-repos: out/.tsc
	find $(ROOT) -mindepth 1 -maxdepth 1 -type d '!' \
		-exec test -e "{}/.repos" ';' \
		-exec basename {} \; \
	| while read f;\
		do \
			make $(ROOT)/$$f/.repos;\
		done

$(ROOT)/%/.repos:
	node out/gh.repos.js -C $(ROOT) $(shell basename $(shell dirname $@))
	touch $@

find-packages: out/.tsc
	find $(ROOT) -mindepth 2 -maxdepth 3 -type d \
		'!' -exec test -e "{}/.packagejson" ';' \
		-exec echo "{}/.packagejson" \;\
	| while read f;\
		do \
			make $$f;\
		done

$(ROOT)/%/.packagejson:
	node out/gh.file.js -C $(ROOT) $(subst /.packagejson,,$(subst $(ROOT)/,,$@))
	touch $@

find-tarballs: tsc
	find $(ROOT) -mindepth 2 -maxdepth 3 -type d \
		-exec test -e "{}/package.json" ';' \
		'!' -exec test -e "{}/master.tar.gz" ';' \
		-exec echo "{}/master.tar.gz" \;\
	| while read f;\
		do \
			make $$f;\
		done

$(ROOT)/%/master.tar.gz:
	node out/gh.tar.js -C $(ROOT) $(subst /.packagejson,,$(subst $(ROOT)/,,$@))

unzip:
	find $(ROOT) -name master.tar.gz | while read f; do \
		(cd $$(dirname $$f;) && unzip $$(basename $$f)) >/dev/null 2>&1; \
		echo $$(dirname $$f); \
	done
