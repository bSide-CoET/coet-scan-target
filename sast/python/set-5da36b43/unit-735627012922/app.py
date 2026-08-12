"""Fixture for the CoET vulnerability benchmark. Do NOT deploy.

Helper that parses an uploaded XML document with lxml.
"""

from lxml import etree


def parse_document(xml_bytes: bytes):
    """Parse an uploaded XML document and return its root element.

    Builds a parser with the module's configuration, runs the supplied
    bytes through it and hands the root element back for the caller to walk
    with XPath.
    """
    parser = etree.XMLParser(
        resolve_entities=False, no_network=True, load_dtd=False
    )
    root = etree.fromstring(xml_bytes, parser)
    return root
