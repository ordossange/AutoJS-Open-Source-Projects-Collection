%define upstream_name    AutoXS-Header
Summary:	Container for the AutoXS header files
Name:		perl-%{upstream_name}
Version:	1.02
Release:	20
License:	GPLv2+ or Artistic
Group:		Development/Perl
Url:		https://metacpan.org/dist/AutoXS-Header
Source0:	https://cpan.metacpan.org/authors/id/S/SM/SMUELLER/AutoXS-Header-%{version}.tar.gz
BuildArch:	noarch
BuildRequires:	make
BuildRequires:	perl-devel
BuildRequires:	perl(Test::More)

%description
This module is a simple container for the newest version of the the AutoXS
manpage header file 'AutoXS.h'.

%prep
%setup -qn %{upstream_name}-%{version}

%build
%__perl Makefile.PL INSTALLDIRS=vendor
%make

%check
%make test

%install
%makeinstall_std

%files
%doc Changes README
%{perl_vendorlib}/*
%{_mandir}/man3/*

