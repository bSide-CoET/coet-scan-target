"""Fixture for the CoET vulnerability benchmark. Do NOT deploy.

Helper that parses the service's XML configuration blob with lxml.
"""

from lxml import etree


def parse_config(xml_bytes: bytes):
    """Parse an XML configuration blob.

    Builds a parser with the module's configuration, runs the supplied
    bytes through it and returns the parsed tree for the settings loader to
    read.
    """
    parser = etree.XMLParser(load_dtd=False, resolve_entities=False)
    return etree.fromstring(xml_bytes, parser)
